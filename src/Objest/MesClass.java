package Objest;

public class MesClass {
    private Integer ID;
    private String IP;
    private String line_db_name;
    private String table_name;
    private String product_qr_code;
    private String product_model;
    private String production_date;
    private String collection_item_code;
    private String collection_item_desc;
    private String collection_value;
    private String creat_time;
    private String station_code;
    private String plcid;
    private String reserved_field2;

    @Override
    public String toString() {
        return "MesClass{" +
                "ID=" + ID +
                ", IP='" + IP + '\'' +
                ", line_db_name='" + line_db_name + '\'' +
                ", table_name='" + table_name + '\'' +
                ", product_qr_code='" + product_qr_code + '\'' +
                ", product_model='" + product_model + '\'' +
                ", production_date='" + production_date + '\'' +
                ", collection_item_code='" + collection_item_code + '\'' +
                ", collection_item_desc='" + collection_item_desc + '\'' +
                ", collection_value='" + collection_value + '\'' +
                ", creat_time='" + creat_time + '\'' +
                ", station_code='" + station_code + '\'' +
                ", plcid='" + plcid + '\'' +
                ", reserved_field2='" + reserved_field2 + '\'' +
                '}';
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getIP() {
        return IP;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public String getLine_db_name() {
        return line_db_name;
    }

    public void setLine_db_name(String line_db_name) {
        this.line_db_name = line_db_name;
    }

    public String getTable_name() {
        return table_name;
    }

    public void setTable_name(String table_name) {
        this.table_name = table_name;
    }

    public String getProduct_qr_code() {
        return product_qr_code;
    }

    public void setProduct_qr_code(String product_qr_code) {
        this.product_qr_code = product_qr_code;
    }

    public String getProduct_model() {
        return product_model;
    }

    public void setProduct_model(String product_model) {
        this.product_model = product_model;
    }

    public String getProduction_date() {
        return production_date;
    }

    public void setProduction_date(String production_date) {
        this.production_date = production_date;
    }

    public String getCollection_item_code() {
        return collection_item_code;
    }

    public void setCollection_item_code(String collection_item_code) {
        this.collection_item_code = collection_item_code;
    }

    public String getCollection_item_desc() {
        return collection_item_desc;
    }

    public void setCollection_item_desc(String collection_item_desc) {
        this.collection_item_desc = collection_item_desc;
    }

    public String getCollection_value() {
        return collection_value;
    }

    public void setCollection_value(String collection_value) {
        this.collection_value = collection_value;
    }

    public String getCreat_time() {
        return creat_time;
    }

    public void setCreat_time(String creat_time) {
        this.creat_time = creat_time;
    }

    public String getStation_code() {
        return station_code;
    }

    public void setStation_code(String station_code) {
        this.station_code = station_code;
    }

    public String getPlcid() {
        return plcid;
    }

    public void setPlcid(String plcid) {
        this.plcid = plcid;
    }

    public String getReserved_field2() {
        return reserved_field2;
    }

    public void setReserved_field2(String reserved_field2) {
        this.reserved_field2 = reserved_field2;
    }

    public MesClass(Integer ID, String IP, String line_db_name, String table_name, String product_qr_code, String product_model, String production_date, String collection_item_code, String collection_item_desc, String collection_value, String creat_time, String station_code, String plcid, String reserved_field2) {
        this.ID = ID;
        this.IP = IP;
        this.line_db_name = line_db_name;
        this.table_name = table_name;
        this.product_qr_code = product_qr_code;
        this.product_model = product_model;
        this.production_date = production_date;
        this.collection_item_code = collection_item_code;
        this.collection_item_desc = collection_item_desc;
        this.collection_value = collection_value;
        this.creat_time = creat_time;
        this.station_code = station_code;
        this.plcid = plcid;
        this.reserved_field2 = reserved_field2;
    }

    public MesClass() {
    }
}
