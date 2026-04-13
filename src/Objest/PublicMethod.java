package Objest;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PublicMethod {
    public Double getDoubleSafely(ResultSet rs, String columnName) throws SQLException {
        String value = rs.getString(columnName);
        if (value == null || value == "Inf" || value == "未启用" || value.trim().isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static double conDouble(String value){
        if (value == null || value == "Inf" || value.trim().isEmpty()|| value == "NULL"||value == "null") {
            return -1.0;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public static float conFloat(String value){
        if (value == null || value == "Inf" || value.trim().isEmpty()|| value == "NULL"||value == "null"|| "Inf".equals(value)) {
            return -1.0f;
        }
        try {
            return Float.parseFloat(value);
        } catch (NumberFormatException e) {
            return -1.0f;
        }
    }

    static Integer convertSpecialField(Object value) {
        if ("OK".equals(value)) {
            return 1;
        } else if ("NG".equals(value)) {
            return 0;
        } else {
            return null; // Non-"OK"/"NG" values become NULL
        }
    }


}
