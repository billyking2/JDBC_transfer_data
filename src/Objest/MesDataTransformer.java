package Objest;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;

import static Objest.PublicMethod.convertSpecialField;

public class MesDataTransformer {
    // Fields to exclude from becoming collection items
    private static final Set<String> EXCLUDED_FIELDS = new HashSet<>(Arrays.asList(
            "ID", "产品二维码", "产品型号", "生产日期", "总成", "FT", "RT", "泄漏结果" // Add others as needed
    ));

    public static Integer checkBit(Object data) {
        if (data == "OK" || "OK".equals(data)) {
            return 1;
        } else if (data == "NG" || "NG".equals(data)) {
            return 0;
        } else {
            return null;
        }
    }

    public static List<MesClass> transformToMesRecords(
            List<DynamicTableClass> sourceRecord,
            String dbIp,
            String lineDbName) {


        List<MesClass> mesRecords = new ArrayList<>();
        for (DynamicTableClass DynRecord : sourceRecord) {

            Map<String, Object> fields = DynRecord.getFields();


            // Common data for all records
            Integer id = (Integer) fields.get("ID");
            String qrCode = (String) fields.get("产品二维码");
            String model = (String) fields.get("产品型号");
            String prodDate = (String) fields.get("生产日期");

            // Process all fields dynamically
            for (Map.Entry<String, Object> entry : fields.entrySet()) {
                String fieldName = entry.getKey();
                Object fieldValue = entry.getValue();
                String currentTime = String.valueOf(System.currentTimeMillis());
                // Skip excluded fields and null values
                if (EXCLUDED_FIELDS.contains(fieldName) || fieldValue == null) {
                    continue;
                }

                MesClass mes = new MesClass();
                mes.setID(null);
                mes.setIP(dbIp);
                mes.setLine_db_name(lineDbName);
                mes.setTable_name(DynRecord.getTableName());
                mes.setProduct_qr_code(qrCode);
                mes.setProduct_model(model);
                mes.setProduction_date(prodDate);
                mes.setCollection_item_code(null); // Optional: map to codes if needed
                mes.setCollection_item_desc(fieldName);
                mes.setCollection_value(String.valueOf(fieldValue));
                mes.setCreat_time(currentTime);
                mes.setPlcid(String.valueOf(id));
                mesRecords.add(mes);
            }
        }
        return mesRecords;
    }


    public static void merge(DynamicTableClass sourceRecord, MesClass4 target) throws Exception {
        String sourceTable = sourceRecord.getTableName();
        sourceTable = sourceTable.trim().toUpperCase();
        Map<String, Object> sourceFields = sourceRecord.getFields();

        for (Field field : MesClass4.class.getDeclaredFields()) {
            MesClass4.TableFieldMapping mapping = field.getAnnotation(MesClass4.TableFieldMapping.class);
            if (mapping != null) {

                if (sourceTable.equals(mapping.tableName())) {
                    Object sourceValue = sourceFields.get(mapping.sourceField());

                    if (sourceValue != null) {
                        field.setAccessible(true);
                        if ("未启用".equals(sourceValue.toString().trim())) {
                            field.set(target, null);
                            continue;
                        }
                        Class<?> targetType = field.getType();
                        // Handle special fields
                        if (isSpecialField(mapping.sourceField())) {
                            field.set(target, convertSpecialField(sourceValue));
                        }
                        // Default conversion for other fields
                        else {
                            Object convertedValue = convertValue(sourceValue, targetType);
                            field.set(target, convertedValue);
                        }
                    }
                }
            }
        }
    }

    private static boolean isSpecialField(String fieldName) {
        Set<String> specialFields = new HashSet<>(Arrays.asList("流量结果", "总成", "泄漏结果", "压装结果", "视觉结果", "编程结果", "连续性"));
        return specialFields.contains(fieldName);
    }



    private static Object convertValue(Object sourceValue, Class<?> targetType) {
        // If types already match, return as-is
        if (sourceValue == null || sourceValue.toString().trim().isEmpty()) {
            return null;
        }

        if (targetType.isInstance(sourceValue)) {
            return sourceValue;
        }
        String stringValue = sourceValue.toString();
        try{
        if (targetType == String.class) {
            return stringValue;
        } else if (targetType == Float.class || targetType == float.class) {
            return Float.parseFloat(stringValue);
        } else if (targetType == Integer.class || targetType == int.class) {
            return convertSpecialField(stringValue);
        }
        else {
            return null;
        }
        } catch (NumberFormatException e) {
            System.err.println("Failed to convert value: " + stringValue + " to " + targetType);
            return null;
        }
    }
}
