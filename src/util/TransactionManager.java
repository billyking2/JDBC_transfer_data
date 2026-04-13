package util;

import java.io.PrintStream;
import java.lang.reflect.Field;
import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

import Objest.*;

public class TransactionManager extends DataFetcherUtil{
    private final Connection sqlServerConn;
    private final String mysqlUrl;
    private final String mysqlUser;
    private final String mysqlPass;
    private final Set<String> pendingQRCodes = new HashSet<>();
    public TransactionManager(Connection sqlServerConn, String mysqlUrl, String mysqlUser, String mysqlPass) {
        this.sqlServerConn = sqlServerConn;
        this.mysqlUrl = mysqlUrl;
        this.mysqlUser = mysqlUser;
        this.mysqlPass = mysqlPass;
    }


        public void executeTransfer4(DataFetcherUtil fetcher, List<String> tableNames, int maxRecord) throws Exception {
        Connection mysqlConn = null;
        try {
            mysqlConn = DriverManager.getConnection(mysqlUrl, mysqlUser, mysqlPass);
            sqlServerConn.setAutoCommit(false);
            mysqlConn.setAutoCommit(false);

            //  Phase
            Set<String> pendingQRCodes = fetcher.getPendingQRCodes();
            if (!pendingQRCodes.isEmpty()) {
                System.out.println("Processing " + pendingQRCodes.size() + " pending QR codes");
                Map<String, Set<String>> qrCodeToTables = scanQrCodesFromTables(fetcher, tableNames);
                processPendingQRCodes(fetcher, new ArrayList<>(pendingQRCodes), qrCodeToTables, mysqlConn);
            }
            System.out.println("end phase 0 , enter phase 1");
            // Phase 1: First identify all valid QR codes across tables
            Map<String, Set<String>> qrCodeToTables = scanQrCodesFromTables(fetcher,tableNames);

            Map<String, Set<String>> qrCodeToTables2= scanQrCodesFromTables2(fetcher,tableNames);
            int batchSize = maxRecord/2;
            List<String> rt0QrCodes = new ArrayList<>(qrCodeToTables.keySet());

            for (int i = 0; i < rt0QrCodes.size(); i += batchSize) {
                List<String> qrCodeBatch = rt0QrCodes.subList(i, Math.min(i + batchSize, rt0QrCodes.size()));

                processQrCodeBatchWithCache(fetcher, qrCodeBatch, qrCodeToTables, mysqlConn);
                    mysqlConn.commit();
                    System.out.println("Processed " + i + " RT=0 QR codes");
                    System.out.println("why it can not work ");
            }
            // Process RT=1 or NG records (process individually)
            List<String> rt1RecordKeys = new ArrayList<>(qrCodeToTables2.keySet());
            for (int i = 0; i < rt1RecordKeys.size(); i += batchSize) {
                List<String> recordKeyBatch = rt1RecordKeys.subList(i, Math.min(i + batchSize, rt1RecordKeys.size()));
                processIndividualRecords(fetcher, recordKeyBatch, qrCodeToTables2, mysqlConn);
                    mysqlConn.commit();
                    System.out.println("Processed " + i + " RT=1/NG records");

            }
            sqlServerConn.commit();
            mysqlConn.commit();
        } catch (Exception e) {
            // Error handling
            sqlServerConn.rollback();
            if (mysqlConn != null) mysqlConn.rollback();
            throw e;
        } finally {
            // Cleanup
            if (mysqlConn != null) mysqlConn.close();
            sqlServerConn.setAutoCommit(true);
        }
    }

    private Map<String, Set<String>> scanQrCodesFromTables(DataFetcherUtil fetcherUtil,List<String> tableNames) throws SQLException {
        Map<String, Set<String>> qrCodeToTables = new HashMap<>();
        System.out.println("start scan RT=0");

        for (String tableName : tableNames) {
            String condition = fetcherUtil.getLastIdCondition2(tableName);
            int maxId = 0;
            String qrCodeQuery = "SELECT DISTINCT TOP(100) 产品二维码,ID FROM " + tableName +
                    " WHERE RT = '0' AND 总成='OK' AND " + condition + " ORDER BY ID DESC ";

            try (PreparedStatement ps = sqlServerConn.prepareStatement(qrCodeQuery);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String qrCode = rs.getString(1).trim();
                    int id = rs.getInt(2);
                    System.out.println("this is qrCode " + qrCode + " in table " + tableName);
                    qrCodeToTables.computeIfAbsent(qrCode, k -> new HashSet<>()).add(tableName);
                    if (id > maxId) maxId = id;
                }

            }
            fetcherUtil.updateLastProcessedId2(tableName,maxId);
        }

        return qrCodeToTables;
    }
    private Map<String, Set<String>> scanQrCodesFromTables2(DataFetcherUtil fetcherUtil,List<String> tableNames) throws SQLException {
        Map<String, Set<String>> qrCodeToTables = new LinkedHashMap<>();  // Preserves insertion order
        System.out.println("start scan RT=1");
        for (String tableName : tableNames) {
            // Get all RT=1 OR 总成=NG records (no DISTINCT since we want all occurrences)
            String condition = fetcherUtil.getLastIdCondition2(tableName);
            int maxId=0;
            String qrCodeQuery = "SELECT TOP (100) 产品二维码, ID FROM " + tableName +
                    " WHERE (RT = '1' OR 总成 = 'NG') AND " + condition + " ORDER BY ID DESC";

            try (PreparedStatement ps = sqlServerConn.prepareStatement(qrCodeQuery);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String qrCode = rs.getString(1).trim();
                    int id = rs.getInt(2);
                    // Create unique key for each record (QR + ID)
                    String recordKey = qrCode + "|" + id;
                    // Track which tables this record came from
                    System.out.println("this is qrCode " + qrCode + " in table " + tableName);
                    qrCodeToTables.computeIfAbsent(recordKey, k -> new HashSet<>()).add(tableName);
                    if (id > maxId) maxId = id;
                }

            }
            fetcherUtil.updateLastProcessedId(tableName,maxId);
        }
        return qrCodeToTables;
    }
    // New method to process RT=1/NG records individually
    private void processIndividualRecords(DataFetcherUtil fetcher,
                                          List<String> recordKeys,
                                          Map<String, Set<String>> qrCodeToTables2,
                                          Connection mysqlConn) throws Exception {
        List<MesClass4> mesDataList = new ArrayList<>();
        for (String recordKey : recordKeys) {
            String[] parts = recordKey.split("\\|");
            String qrCode = parts[0];
            String id = parts[1];
            for (String tableName : qrCodeToTables2.get(recordKey)) {
                // Fetch the specific record
                DynamicTableClass record = fetchSpecificRecord(tableName, qrCode, id);
                String model = (String) record.getFields().get("产品型号");
                // Create new MesClass4 for each record (no merging)
                MesClass4 mes4 = new MesClass4();
                mes4.setPRO_CODE(qrCode);

                if (model != null && !model.trim().isEmpty()) {
                    mes4.setPRO_Model(model.trim());
                }

                MesDataTransformer.merge(record, mes4);
                mesDataList.add(mes4);
            }
        }
        // Insert all individual records
        if (!mesDataList.isEmpty()) {
            insertToMySQL4(mysqlConn, mesDataList);
        }
    }

    private DynamicTableClass fetchSpecificRecord(String tableName, String qrCode, String id) throws SQLException {
        String query = "SELECT * FROM " + tableName +
                " WHERE 产品二维码 = ? AND ID = ?";

        try (PreparedStatement ps = sqlServerConn.prepareStatement(query)) {
            ps.setString(1, qrCode);
            ps.setInt(2, Integer.parseInt(id));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    DynamicTableClass record = new DynamicTableClass(tableName);
                    record.createFromResultSet(rs);
                    return record;
                }
            }
        }
        return null;
    }



    private void processQrCodeBatchWithCache(DataFetcherUtil fetcher,
                                             List<String> qrCodeBatch,
                                             Map<String, Set<String>> qrCodeToTables,
                                             Connection mysqlConn) throws Exception {

        // Cache for this batch
        Map<String, MesClass4> qrCodeToMesClass4 = new HashMap<>();
        Map<String, Set<String>> processedTablesPerQr = new HashMap<>();
        int countnumberoftable=0;

        // Process each table that contains these QR codes
        for (String tableName : getUniqueTablesForQrCodes(qrCodeBatch, qrCodeToTables)) {
            // Fetch records for this table that match our QR codes
            countnumberoftable++;
            List<DynamicTableClass> records = fetchRecordsForTable(tableName, qrCodeBatch);

            // Process each record and update cache
            for (DynamicTableClass record : records) {
                String qrCode = record.getProductQrCode();
                MesClass4 mes4Data = qrCodeToMesClass4.computeIfAbsent(qrCode, k -> {
                    MesClass4 newObj = new MesClass4();
                    newObj.setPRO_CODE(qrCode);

                    String model = (String) record.getFields().get("产品型号");
                    if (model != null && !model.trim().isEmpty()) {
                        newObj.setPRO_Model(model.trim());
                    }

                    return newObj;
                });

                // Update the MesClass4 with data from this table
                updateMesClass4FromRecord(mes4Data, record, tableName);

                // Track that we've processed this table for the QR code
                processedTablesPerQr.computeIfAbsent(qrCode, k -> new HashSet<>()).add(tableName);
            }
        }

        // Insert completed records (where we've processed all expected tables)
        insertCompletedRecords(mysqlConn, qrCodeToMesClass4, processedTablesPerQr, qrCodeToTables,countnumberoftable);
    }


    private List<String> getUniqueTablesForQrCodes(List<String> qrCodes,
                                                   Map<String, Set<String>> qrCodeToTables) {
        return qrCodes.stream()
                .flatMap(qr -> qrCodeToTables.getOrDefault(qr, Collections.emptySet()).stream())
                .distinct()
                .collect(Collectors.toList());
    }

    private List<DynamicTableClass> fetchRecordsForTable(String tableName, List<String> qrCodes) throws SQLException {
        List<DynamicTableClass> records = new ArrayList<>();
        int maxParamsPerBatch = 2000; // Stay safely under 2100 limit

        // Process in batches
        for (int i = 0; i < qrCodes.size(); i += maxParamsPerBatch) {
            List<String> batch = qrCodes.subList(i, Math.min(i + maxParamsPerBatch, qrCodes.size()));

            String inClause = String.join(",", Collections.nCopies(batch.size(), "?"));
            String query = "SELECT * FROM " + tableName + " WHERE 产品二维码 IN (" + inClause + ")" +
                    " ORDER BY ID DESC";

            try (PreparedStatement ps = sqlServerConn.prepareStatement(query)) {
                for (int j = 0; j < batch.size(); j++) {
                    ps.setString(j + 1, batch.get(j));
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        DynamicTableClass record = new DynamicTableClass(tableName);
                        record.createFromResultSet(rs);
                        records.add(record);
                    }
                }
            }
        }
        return records;
    }
    private void updateMesClass4FromRecord(MesClass4 mes4Data, DynamicTableClass record, String tableName) {
        try {
            String model= (String) record.getFields().get("产品型号");
            // Use the existing merge function from MesDataTransformer
            MesDataTransformer.merge(record, mes4Data);
            mes4Data.incrementTableCount();

            if (mes4Data.getPRO_Model() == null || mes4Data.getPRO_Model() == "null" ) {
                mes4Data.setPRO_Model(model);
            }
            System.out.println("AFTER MERGE fix- Model: " + mes4Data.getPRO_Model());
        } catch (Exception e) {
            System.err.println("Error updating MesClass4 from record: " + e.getMessage());
            e.printStackTrace();
        }
    }

        private String buildInsertSql(List<Field> fields, String tableName) {
        StringBuilder sql = new StringBuilder("INSERT INTO ").append(tableName).append(" (");
        StringBuilder placeholders = new StringBuilder("VALUES (");
        boolean first = true;
        for (Field field : fields) {
            if ("L001_ID".equalsIgnoreCase(field.getName()) ) {
                continue; // Skip ID field
            }

            if (!first) {
                sql.append(", ");
                placeholders.append(", ");
            }
            sql.append(field.getName());
            placeholders.append("?");
            first = false;
        }
        sql.append(", ");
        placeholders.append(", ");
        sql.append(" C_DATE ");
        placeholders.append("?");
        return sql.append(") ").append(placeholders).append(")").toString();
    }
    private void insertCompletedRecords(Connection mysqlConn,
                                        Map<String, MesClass4> qrCodeToMesClass4,
                                        Map<String, Set<String>> processedTablesPerQr,
                                        Map<String, Set<String>> qrCodeToTables,
                                        int numberOfTable) throws SQLException {
        System.out.println("enter insert completed");
        // Filter to only include records where all expected tables have been processed

        List<MesClass4> completedRecords = new ArrayList<>();
        DataFetcherUtil fetcher = this; // Since TransactionManager extends DataFetcherUtil
        for (Map.Entry<String, MesClass4> entry : qrCodeToMesClass4.entrySet()) {
            String qrCode = entry.getKey();
            MesClass4 mesData = entry.getValue();
            Set<String> processedTables = processedTablesPerQr.getOrDefault(qrCode, Collections.emptySet());
            Set<String> expectedTables = qrCodeToTables.get(qrCode);

            if (mesData.getTableCount() >= numberOfTable) {
                completedRecords.add(entry.getValue());
                fetcher.removePendingQR(qrCode);
            } else {
                fetcher.addPendingQR(qrCode);
            }
        }

        // Use your existing insert method
        if (!completedRecords.isEmpty()) {
            insertToMySQL4(mysqlConn, completedRecords);
        }
    }
    private void insertToMySQL4(Connection mysqlConn, List<MesClass4> mes4DataList) throws SQLException {
        if (mes4DataList.isEmpty()) return;
        System.out.println("enter insert");
        // Get all fields and filter out L001_ID
        List<Field> fields = Arrays.stream(MesClass4.class.getDeclaredFields())
                .filter(f -> !"L001_ID".equalsIgnoreCase(f.getName())&&
                        !"tableCount".equalsIgnoreCase(f.getName()))
                .collect(Collectors.toList());

        String sql = buildInsertSql(fields, "L001_test");


        try (PreparedStatement ps = mysqlConn.prepareStatement(sql)) {
            int batchSize = 5000;
            int count = 0;
            int count_para=0;
            for (MesClass4 data : mes4DataList) {
                int paramIndex = 1;
                for (Field field : fields) {
                    field.setAccessible(true);
                    Object value = field.get(data);
                    ps.setObject(paramIndex++, value);
                }
                count_para=paramIndex;
                java.sql.Timestamp timestamp = new java.sql.Timestamp(System.currentTimeMillis());
                ps.setObject(count_para,timestamp);
                ps.addBatch();
                if (++count % batchSize == 0) {
                    ps.executeBatch();
                }
            }
            ps.executeBatch();
            System.out.println("Batch executed successfully. " );

        } catch (IllegalAccessException e) {
            throw new SQLException("Reflection failed", e);
        }
    }
    // Add this new method to process pending QRs
    private void processPendingQRCodes(DataFetcherUtil fetcher,
                                       List<String> pendingQRCodes,
                                       Map<String, Set<String>> qrCodeToTables,
                                       Connection mysqlConn) throws Exception {
        Map<String, MesClass4> qrCodeToMesClass4 = new HashMap<>();
        Map<String, Set<String>> processedTablesPerQr = new HashMap<>();
        int countnumberoftable=0;
        for (String tableName : getUniqueTablesForQrCodes(pendingQRCodes, qrCodeToTables)) {
            List<DynamicTableClass> records = fetchRecordsForTable(tableName, pendingQRCodes);
            countnumberoftable++;
            for (DynamicTableClass record : records) {
                String qrCode = record.getProductQrCode();
                MesClass4 mes4Data = qrCodeToMesClass4.computeIfAbsent(qrCode, k -> {
                    MesClass4 newObj = new MesClass4();
                    newObj.setPRO_CODE(qrCode);

                    String model = (String) record.getFields().get("产品型号");
                    if (model != null && !model.trim().isEmpty()) {
                        newObj.setPRO_Model(model.trim());
                    }

                    return newObj;
                });
                updateMesClass4FromRecord(mes4Data, record, tableName);
                processedTablesPerQr.computeIfAbsent(qrCode, k -> new HashSet<>()).add(tableName);
            }
        }

        // Check completion status for each pending QR
        for (String qrCode : pendingQRCodes) {
            Set<String> processedTables = processedTablesPerQr.getOrDefault(qrCode, Collections.emptySet());
            Set<String> expectedTables = qrCodeToTables.get(qrCode);

            if (processedTables.equals(expectedTables)) {
                fetcher.removePendingQR(qrCode);
            }
        }

        // Insert completed records
        insertCompletedRecords(mysqlConn, qrCodeToMesClass4, processedTablesPerQr, qrCodeToTables,countnumberoftable);
    }



}