import Objest.*;
import org.junit.Test;
import util.DataFetcherUtil;
import util.JDBCUtil;
import util.TransactionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
public class Main {
    private static Connection connection;
    private static ScheduledExecutorService executor;
    private static final AtomicBoolean running = new AtomicBoolean(true);

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        DataFetcherUtil fetcher = new DataFetcherUtil();

        // Initialize connection once (reused across runs)
        connection = JDBCUtil.getConnection();

        // Shutdown hook for Ctrl+X
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutting down gracefully...");
            JDBCUtil.release();
            running.set(false);
            return;
        }));

        System.out.println("Choose an option:");
        System.out.println("1 - Clean stored data ");
        System.out.println("2 - Start periodic data fetching ");
        System.out.print("Enter your choice (1 or 2): ");

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = today.format(formatter);

        int choice = scanner.nextInt();
        scanner.close();

        if (choice == 1) {
            fetcher.resetState();
            fetcher.clearPersistedState();
            JDBCUtil.release();
            System.out.println("Data state cleaned.");

        } else if (choice == 2) {
            startPeriodicFetching(fetcher);
        } else if (choice == 3) {
            runMainLogic2(fetcher);
        } else {
            System.err.println("Invalid choice. Exiting.");
            return;
        }
    }


    private static void startPeriodicFetching(DataFetcherUtil fetcher) {
        executor = Executors.newSingleThreadScheduledExecutor();
        int initialDelay = 0;
        int period = 6; // seconds

        executor.scheduleAtFixedRate(() -> {
            if (!running.get()) {
                executor.shutdown();
                return;
            }
            try {
                runMainLogic2(fetcher);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, initialDelay, period, TimeUnit.SECONDS);
    }


    private static void printServerInfo(Connection connection) throws SQLException {
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT convert(varchar(100), CONNECTIONPROPERTY('local_net_address')) AS [IP Address]");
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println("Server IP: " + rs.getString(1));
            }
        }

        try (PreparedStatement ps = connection.prepareStatement("SELECT DB_NAME()")) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Database: " + rs.getString(1));
            }
        }
    }


    private static void runMainLogic2(DataFetcherUtil fetcher) throws Exception {
        List<String> tableNames = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(
                "SELECT name FROM sys.tables WHERE name NOT IN ('DATA', 'ST10L') ORDER BY name");
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                tableNames.add(resultSet.getString(1));
            }
        }


        TransactionManager txManager = new TransactionManager(
                connection,
                "jdbc:sqlserver://192.168.17.231:1433;databaseName=mes_d;rewriteBatchedStatements=true;sendStringParametersAsUnicode=false;useBulkCopyForBatchInsert=true;responseBuffering=adaptive;delayLoadingLobs=true",
                "sa",
                "lx@123456"
        );
            Long start =System.currentTimeMillis();
        if (!tableNames.isEmpty()) {
            txManager.executeTransfer4(fetcher, tableNames, 60000);
            printServerInfo(connection);
            Long end = System.currentTimeMillis();

           System.out.println("time spend "+ (end-start) );
        }
    }
}