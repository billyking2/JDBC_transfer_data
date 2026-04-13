package util;

import Objest.DataFetcher;
import Objest.DynamicTableClass;

import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class DataFetcherUtil {
    private static final String STATE_FILE = "processed_ids.state";
    private static final String LAST_ID_FILE = "last_processed_ids.state";
    private static final int MAX_PROCESSED_IDS_PER_TABLE = 5000;

    private final Map<String, Integer> lastProcessedIds = new ConcurrentHashMap<>();
    private final Set<Integer> skippedIds = Collections.synchronizedSet(new LinkedHashSet<>());
    private transient Map<String, Set<Integer>> processedIds = Collections.synchronizedMap(loadProcessedIds());
    private final Map<Integer, Integer> skipCountMap = new ConcurrentHashMap<>();
    private static final int MAX_SKIP_COUNT = 3; // Max times to skip before giving up


    private static final String PENDING_QR_FILE = "pending_qr_codes.state";
    private final Set<String> pendingQRCodes = Collections.synchronizedSet(new LinkedHashSet<>());
    private static final String LAST_ID_2 = "last_processed_ids.state";
    private final Map<String, Integer> lastProcessedIds2= new ConcurrentHashMap<>();


    public DataFetcherUtil() {
        // Load both processed IDs and last processed IDs
        this.processedIds = Collections.synchronizedMap(loadProcessedIds());
        Map<String, Integer> loadedLastIds = loadLastProcessedIds();
        this.lastProcessedIds.putAll(loadedLastIds);
        this.pendingQRCodes.addAll(loadPendingQRCodes());
        // Initialize lastProcessedIds from processedIds if empty
        if (lastProcessedIds.isEmpty()) {
            processedIds.forEach((tableName, ids) -> {
                if (!ids.isEmpty()) {
                    int maxId = Collections.max(ids);
                    lastProcessedIds.put(tableName, maxId);
                }
            });
        }
    }

    private Set<String> loadPendingQRCodes() {
        File file = new File(PENDING_QR_FILE);
        if (!file.exists()) return new HashSet<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Set<String>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error loading pending QRs: " + e.getMessage());
            return new HashSet<>();
        }
    }
    public synchronized void savePendingQRCodes() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PENDING_QR_FILE))) {
            oos.writeObject(new HashSet<>(pendingQRCodes));
        } catch (Exception e) {
            System.err.println("Error saving pending QRs: " + e.getMessage());
        }
    }

    public synchronized void addPendingQR(String qrCode) {
        pendingQRCodes.add(qrCode);
        savePendingQRCodes();
    }

    public synchronized void removePendingQR(String qrCode) {
        pendingQRCodes.remove(qrCode);
        savePendingQRCodes();
    }

    public Set<String> getPendingQRCodes() {
        return new HashSet<>(pendingQRCodes);
    }

    // Corrected loadProcessedIds method
    @SuppressWarnings("unchecked")
    private Map<String, Set<Integer>> loadProcessedIds() {
        File file = new File(STATE_FILE);
        if (!file.exists()) {
            return new HashMap<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof Map) {
                Map<String, ?> rawMap = (Map<String, ?>) obj;
                Map<String, Set<Integer>> newMap = new HashMap<>();

                rawMap.forEach((tableName, value) -> {
                    if (value instanceof Set) {
                        // Already in correct format
                        newMap.put(tableName, new HashSet<>((Set<Integer>) value));
                    }
                });
                return newMap;
            }
        } catch (Exception e) {
            System.err.println("Error loading processed IDs: " + e.getMessage());
        }
        return new HashMap<>();
    }

    // Method to save processed IDs (Map<String, Set<Integer>>)
    void saveProcessedIds() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STATE_FILE))) {
            // Create a serializable copy
            Map<String, Set<Integer>> serializableMap = new HashMap<>();
            processedIds.forEach((k, v) -> serializableMap.put(k, new HashSet<>(v)));
            oos.writeObject(serializableMap);
        } catch (Exception e) {
            System.err.println("Error saving processed IDs: " + e.getMessage());
        }
    }

    // Method to load last processed IDs (Map<String, Integer>)
    @SuppressWarnings("unchecked")
    private Map<String, Integer> loadLastProcessedIds() {
        File file = new File(LAST_ID_FILE);
        if (!file.exists()) {
            return new HashMap<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<String, Integer>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error loading last processed IDs: " + e.getMessage());
            return new HashMap<>();
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, Integer> loadLastProcessedIds2() {
        File file = new File(LAST_ID_2);
        if (!file.exists()) {
            return new HashMap<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<String, Integer>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Error loading last processed IDs: " + e.getMessage());
            return new HashMap<>();
        }
    }

    // Method to save last processed IDs (Map<String, Integer>)
    void saveLastProcessedIds() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(LAST_ID_FILE))) {
            oos.writeObject(new HashMap<>(lastProcessedIds));
        } catch (Exception e) {
            System.err.println("Error saving last processed IDs: " + e.getMessage());
        }
    }

    void saveLastProcessedIds2() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(LAST_ID_2))) {
            oos.writeObject(new HashMap<>(lastProcessedIds));
        } catch (Exception e) {
            System.err.println("Error saving last processed IDs: " + e.getMessage());
        }
    }

    public int getLastProcessedId(String tableName) {
        return lastProcessedIds.getOrDefault(tableName, 0);
    }
    public int getLastProcessedId2(String tableName) {
        return lastProcessedIds2.getOrDefault(tableName, 0);
    }
    public synchronized void updateLastProcessedId(String tableName, int maxId) {
        if (maxId > lastProcessedIds.getOrDefault(tableName, 0)) {
            lastProcessedIds.put(tableName, maxId);
            saveLastProcessedIds();
        }
    }
    public synchronized void updateLastProcessedId2(String tableName, int maxId) {
        if (maxId > lastProcessedIds2.getOrDefault(tableName, 0)) {
            lastProcessedIds2.put(tableName, maxId);
            saveLastProcessedIds();
        }
    }
    public String getLastIdCondition(String tableName) {
        int lastId = getLastProcessedId(tableName);
        return lastId > 0 ? "ID > " + lastId : "1=1";
    }
    public String getLastIdCondition2(String tableName) {
        int lastId = getLastProcessedId2(tableName);
        return lastId > 0 ? "ID > " + lastId : "1=1";
    }

    public void clearLast_processed_ids()
    {
        new File(LAST_ID_FILE).delete();
        lastProcessedIds.clear();
    }
    public void clearLast_processed_ids2()
    {
        new File(LAST_ID_2).delete();
        lastProcessedIds2.clear();
    }
    public void clearPending_qr_code(){
        new File(PENDING_QR_FILE).delete();
        pendingQRCodes.clear();
    }
    public void clearPersistedState() {
        new File(STATE_FILE).delete();
        processedIds.clear();
    }

    public void resetState() {
        processedIds.clear();
        skippedIds.clear();
        lastProcessedIds.clear();
        skipCountMap.clear();
        clearPersistedState();
        clearLast_processed_ids();
        clearPending_qr_code();
        clearLast_processed_ids2();
    }

}