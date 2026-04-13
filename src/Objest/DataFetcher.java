package Objest;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface DataFetcher<T extends DataFetcher<T>> {
    List<T> fetchData(Connection connection,String sql) throws SQLException, IllegalAccessException;
    boolean hasAnyNullFields() throws IllegalAccessException, SQLException;
    void createFromResultSet(ResultSet rs) throws SQLException;
    String getTableName();


    Integer getInteger(String id);

    void setTableName(String tableName);

    String getProcessedIdsCondition(String tableName);
}
