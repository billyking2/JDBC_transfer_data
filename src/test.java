import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.junit.Test;
import util.DataFetcherUtil;
import util.JDBCUtil;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

public class test {
    private boolean running = true;
    private final Set<Integer> skippedIds = new LinkedHashSet<>();
    private final Set<Integer> processedIds = new HashSet<>(); // Track all processed IDs


    @Test
    public void TestConnection() {
        //since same thread, only 1 connection
        Connection connection1 = JDBCUtil.getConnection();
        Connection connection2 = JDBCUtil.getConnection();
        Connection connection3 = JDBCUtil.getConnection();


        System.out.println(connection1);
        System.out.println(connection2);
        System.out.println(connection3);

        JDBCUtil.release();

    }

    @Test
    public void testDruidSoft () throws Exception {

        Properties properties = new Properties();

        InputStream inputStream= getClass().getClassLoader()
                .getResourceAsStream("db.properties");

        properties.load(inputStream);

        DataSource dataSource=  DruidDataSourceFactory.createDataSource(properties);

        Connection connection = dataSource.getConnection();
        System.out.println(connection);

        connection.close();
    }

    @Test
    public void testDirectConnection() throws SQLException {
        String url = "jdbc:sqlserver://192.168.17.231:1433;databaseName=mes_d;useBulkCopyForBatchInsert=true;rewriteBatchedStatements=true;sendStringParametersAsUnicode=false";
        try (Connection conn = DriverManager.getConnection(url, "sa", "lx@123456")) {
            System.out.println("Connected successfully!");
            System.out.println("Database: " + conn.getMetaData().getDatabaseProductName());
        }

        String url2 = "jdbc:sqlserver://192.168.12.66:1433;databaseName=DYF2;encrypt=true;trustServerCertificate=true";
        try (Connection conn2 = DriverManager.getConnection(url2, "sa", "123456")) {
            System.out.println("Connected successfully!");
            System.out.println("Database: " + conn2.getMetaData().getDatabaseProductName());
        }
    }



    @Test
    public void testMany() throws  SQLException{
        String url = "jdbc:sqlserver://LAPTOP-3A24ITH1\\SQLEXPRESS;databaseName=msdb;integratedSecurity=true;";

        // 2. Load SQL Server native library for Windows Auth
        System.setProperty("java.library.path", "lib");

        // Then load the library
        System.loadLibrary("sqljdbc_auth");

        Connection connection= DriverManager.getConnection(url);

        String sql="INSERT INTO msdb.dbo.table (ID,产品二维码,产品型号,生产日期,总成,泄漏结果,泄漏量,电阻值1,电阻值2,泄漏压力,流量结果,流量,流量压力,打标内容,O位电压,满位电压,打开电压,连续性,周期,FT,RT,added) VALUES ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
        PreparedStatement preparedStatement= connection.prepareStatement(sql) ;

        long start=System.currentTimeMillis();
        for (int i=1;i<1000;i++){
            preparedStatement.setInt(1,i);
            preparedStatement.setString(2,"http://gay.com"+i);
            preparedStatement.setString(3,"898"+i);
            preparedStatement.setString(4,"2025"+i);
            preparedStatement.setString(5,"OK"+i);
            preparedStatement.setString(6,"OK1"+i);
            preparedStatement.setString(7,"OK2"+i);
            preparedStatement.setString(8,"99"+i);
            preparedStatement.setString(9,"2"+i);
            preparedStatement.setString(10,"7"+i);
            preparedStatement.setString(11,"88.8"+i);
            preparedStatement.setString(12,"OK3"+i);
            preparedStatement.setString(13,"989"+i);
            preparedStatement.setString(14,"OK4"+i);
            preparedStatement.setString(15,"23"+i);
            preparedStatement.setString(16,"13"+i);
            preparedStatement.setString(17,"17"+i);
            preparedStatement.setString(18,"OK"+i);
            preparedStatement.setString(19,"77"+i);
            preparedStatement.setString(20,"1"+i);
            preparedStatement.setString(21,"TRUE"+i);


            preparedStatement.addBatch();
        }
        preparedStatement.executeBatch();
        long end=System.currentTimeMillis();

        System.out.println("time spend: "+(end-start));

        preparedStatement.close();
        connection.close();
    }




    private void checkIfIdExistsInDatabase(Connection connection, int id) throws SQLException {
        String sql = "SELECT 1 FROM ST70 WHERE ID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("  -> ID " + id + " exists in database but wasn't processed");
                } else {
                    System.out.println("  -> ID " + id + " doesn't exist in database");
                }
            }
        }
    }

    @Test
    public void testconn() throws SQLException {
        Connection connect_mysql = DriverManager.getConnection("jdbc:mysql://192.168.17.231:3307/mes_t","root","123456");
        System.out.println(connect_mysql);
    }

    @Test
    public void testResetState() {
        DataFetcherUtil util = new DataFetcherUtil();

        util.resetState();
    }
}
