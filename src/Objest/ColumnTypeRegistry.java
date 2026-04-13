package Objest;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ColumnTypeRegistry extends PublicMethod{
    private static final Map<String, Class<?>> TYPE_MAPPINGS = new HashMap<>();
    private static final Properties properties = new Properties();
    private static boolean initialized = false;

    static {

        initialize();

    }

    private static synchronized void initialize() {
        if (!initialized) {
            loadProperties();

            initializeMappings();

            initialized = true;
        }
    }

    private static void loadProperties() {
        // Try with standard path first
        InputStream input = ColumnTypeRegistry.class.getClassLoader()
                .getResourceAsStream("column_types.properties");

        if (input == null) {
            // If not found, try with leading slash
            input = ColumnTypeRegistry.class.getClassLoader()
                    .getResourceAsStream("/column_types.properties");
        }

        if (input == null) {
            throw new RuntimeException("column_types.properties not found in classpath. " +
                    "Please ensure the file is in src/main/resources/");
        }

        try (InputStream finalInput = input) {
            properties.load(finalInput);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load column_types.properties", e);
        }
    }

    private static void initializeMappings() {
        properties.forEach((key, value) -> {
            String columnName = (String) key;
            String typeName = ((String) value).trim();

            Class<?> type;
            switch (typeName.toLowerCase()) {
                case "double":
                    type = Double.class;
                    break;
                case "integer":
                    type = Integer.class;
                    break;
                case "boolean":
                    type = Boolean.class;
                    break;
                case "string":
                    type = String.class;
                    break;
                case "float":
                    type = Float.class;
                    break;
                default:
                    throw new RuntimeException("Unknown type in properties: " + typeName);
            }

            TYPE_MAPPINGS.put(columnName, type);
        });
    }

        public static Class<?> getTypeForColumn(String columnName) {
            return TYPE_MAPPINGS.getOrDefault(columnName, String.class);
        }

    public static Object convertValue(String value, Class<?> targetType) {
        if (value == null) {
            return null;
        }

        try {
            if (targetType == Float.class) {
                // Special handling for Chinese "未启用"
                if ("未启用".equals(value)) {
                    return null; // Or whatever default value you prefer
                }
                return PublicMethod.conFloat(value);
            }

            if (targetType == Double.class) {
                return conDouble(value);
            } else if (targetType == Integer.class) {
                return convertSpecialField(value);
            } else if (targetType == Boolean.class) {
                return parseChineseBoolean(value);
            }
            return value; // Return as String for other types
        } catch (NumberFormatException e) {
            System.err.println("Conversion failed for value: " + value + " to " + targetType);
            return value; // Return original if conversion fails
        }
    }

    private static Boolean parseChineseBoolean(String value) {
        if (value == null) return null;
        String lower = value.trim().toLowerCase();
        return lower.equals("是") || lower.equals("true") || lower.equals("1") || lower.equals("成功");
    }
}