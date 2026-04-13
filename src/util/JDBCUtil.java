package util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCUtil {
    private static DataSource dataSource;
    private static ThreadLocal<Connection> threadLocal= new ThreadLocal<>();
    private static Properties sqlQueries = new Properties();

    static {
        try {
            Properties properties = new Properties();
            InputStream resourceAsStream = JDBCUtil.class.getClassLoader()
                    .getResourceAsStream("db.properties");
            properties.load(resourceAsStream);

            // Add these performance-related properties
            properties.put("initialSize", "10");
            properties.put("minIdle", "5");
            properties.put("maxActive", "50");
            properties.put("maxWait", "30000");
            properties.put("timeBetweenEvictionRunsMillis", "60000");
            properties.put("minEvictableIdleTimeMillis", "300000");
            properties.put("validationQuery", "SELECT 1");
            properties.put("testWhileIdle", "true");
            properties.put("testOnBorrow", "true");
            properties.put("testOnReturn", "false");
            properties.put("poolPreparedStatements", "true");
            properties.put("maxPoolPreparedStatementPerConnectionSize", "20");
            properties.put("useGlobalDataSourceStat", "true");

            dataSource = DruidDataSourceFactory.createDataSource(properties);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static Connection getConnection(){
        try {
            Connection connection = threadLocal.get();
            if(connection == null){
                connection= dataSource.getConnection();
                threadLocal.set(connection);
            }
            return connection;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void release(){
        try {
            Connection connection=threadLocal.get();
            if(connection != null){
                threadLocal.remove();
                connection.setAutoCommit(true);
            }
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getSql(String key) {
        String query = sqlQueries.getProperty(key);
        if (query == null) {
            throw new RuntimeException("SQL query not found for key: " + key);
        }
        return query;
    }
}
