package Objest;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class DynamicTableClass implements DataFetcher<DynamicTableClass> {
    private Map<String, Object> fields = new LinkedHashMap<>();
    private String tableName;
    private Map<String, Class<?>> columnTypes = new HashMap<>();



    public DynamicTableClass(String tableName) {
        this.tableName = tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    @Override
    public String getProcessedIdsCondition(String tableName) {
        return "";
    }

    public String getString(String name) {
        return getField(name, String.class);
    }

    public Double getDouble(String name) {
        return getField(name, Double.class);
    }

    public Integer getInteger(String name) {
        return getField(name, Integer.class);
    }

    public Boolean getBoolean(String name) {
        return getField(name, Boolean.class);
    }

    public Float getFloat(String name ) { return getField(name ,Float.class); }

    public <T> T getField(String name, Class<T> type) {
        Object value = fields.get(name);
        if (value != null && !type.isInstance(value)) {
            throw new ClassCastException("Field " + name + " is not of type " + type.getName());
        }
        return (T) value;
    }

    public void setFields(Map<String, Object> fields) {
        this.fields.clear();
        this.fields.putAll(fields);
    }

    public Map<String, Object> getFields() {
        return Collections.unmodifiableMap(fields);
    }

    @Override
    public String getTableName() {
        return tableName;
    }
    public String getFieldValue(String fieldName) {
        return (String) fields.get(fieldName);
    }

    public String getProductModel() {
        return getFieldValue("产品型号");
    }

    @Override
    public void createFromResultSet(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();

        for (int i = 1; i <= columnCount; i++) {
            String columnName = metaData.getColumnName(i);

            String stringValue = resultSet.getString(i);

            Class<?> targetType = ColumnTypeRegistry.getTypeForColumn(columnName);

            columnTypes.put(columnName, targetType);

            Object convertedValue = ColumnTypeRegistry.convertValue(stringValue, targetType);
                fields.put(columnName, convertedValue);

        }
    }

    @Override
    public boolean hasAnyNullFields() {
        Object rtValue = fields.get("RT");
        Object jcValue = fields.get("总成");
        if (rtValue != null && ("1".equals(String.valueOf(rtValue))) ) {
            return false; // RT=1 or RT=0 → pass regardless of other fields
        }

        for (Map.Entry<String, Object> entry : fields.entrySet()) {
            String fieldName = entry.getKey();
            Object value = entry.getValue();
            Class<?> fieldType = ColumnTypeRegistry.getTypeForColumn(fieldName);


            // Skip specific fields if needed
            if ("流水号".equals(fieldName) || "FT".equals(fieldName) || "打开测试电压".equals(fieldName) || "全开测试电压".equals(fieldName)) {
                continue;
            }
            if (fieldName.matches("(\\[)?打开测试电压(\\])?") ||
                    fieldName.matches("(\\[)?全开测试电压(\\])?") ||
                    fieldName.matches("(\\[)?窜动值(\\])?")||
                    fieldName.matches("(\\[)?满位电压(\\])?")||
                    fieldName.matches("(\\[)?打开电压(\\])?")||
                    fieldName.matches("(\\[)?连续性(\\])?")) {
                continue;
            }

            // Universal null check (catches both Java null and DB NULL)
            if (value == null) {
                return true;
            }


            if (! ("OK".equals(jcValue) ) && ! ("NG".equals(jcValue) ) ){
                return true;
            }
            // Handle Double fields with -1.0 convention
            if (fieldType == Double.class) {
                if (value instanceof Double && (Double)value == -1.0) {
                    return true;
                }
                // Additional check for string "-1.0" cases
                if (value instanceof String && "-1.0".equals(value)) {
                    return true;
                }
            }
            if (fieldType == Float.class){
                if (value instanceof Float && (Float)value == -1.0f){
                    return true;
                }
                if (value instanceof String && "-1.0f".equals(value)) {
                    return true;
                }
            }
            // Handle empty strings
            if (fieldType == String.class && value.toString().trim().isEmpty()) {
                return true;
            }

        }
        return false;
    }

    @Override
    public List<DynamicTableClass> fetchData(Connection connection, String sql) throws SQLException {
        List<DynamicTableClass> records = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DynamicTableClass record = new DynamicTableClass(this.tableName);
                record.createFromResultSet(rs);
                if(!record.hasAnyNullFields()){
                records.add(record);
                }
            }
        }
        return records;
    }

    @Override
    public String toString() {
        return "{" +
                "tableName='" + (tableName != null ? tableName : "null") + '\'' +
                ", fields=" + fields +
                '}';
    }

    public Class<DynamicTableClass> getType() {
        return (Class<DynamicTableClass>) this.getClass();
    }

    public DynamicTableClass() {
        // Required for reflection via Class.newInstance()
    }

    public String getProductQrCode() {
        String qr_code = (String) fields.get("产品二维码");
        return qr_code;
    }
}