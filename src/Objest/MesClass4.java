package Objest;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.*;
public class MesClass4 {
    // Primary Key
    private long L001_ID;  // L001_ID

    // Main product code
    private String PRO_CODE;  // PRO_CODE

    // Main product model
    private String PRO_MODEL;

    private int tableCount = 0; // Add this counter

    public void incrementTableCount() {
        tableCount++;
    }

    public int getTableCount() {
        return tableCount;
    }
    // ST00 Station Data
    @TableFieldMapping(tableName = "ST00", sourceField = "总成")
    private Integer L001_ST00_001;
    @TableFieldMapping(tableName = "ST00", sourceField = "压力")
    private Float L001_ST00_002;
    @TableFieldMapping(tableName = "ST00", sourceField = "位移")
    private Float L001_ST00_003;
    @TableFieldMapping(tableName = "ST00", sourceField = "周期")
    private Float L001_ST00_004;
    @TableFieldMapping(tableName = "ST00", sourceField = "FT")
    private String L001_ST00_005;
    @TableFieldMapping(tableName = "ST00", sourceField = "RT")
    private Integer L001_ST00_006;
    @TableFieldMapping(tableName = "ST00", sourceField = "生产日期")
    private String L001_ST00_007;

    // ST10R Station Data
    @TableFieldMapping(tableName = "ST10R", sourceField = "总成")
    private Integer L001_ST10R_001;
    @TableFieldMapping(tableName = "ST10R", sourceField = "打标结果")
    private String L001_ST10R_002;
    @TableFieldMapping(tableName = "ST10R", sourceField = "电机二维码")
    private String L001_ST10R_003;
    @TableFieldMapping(tableName = "ST10R", sourceField = "转速")
    private Float L001_ST10R_004;
    @TableFieldMapping(tableName = "ST10R", sourceField = "电流")
    private Float L001_ST10R_005;
    @TableFieldMapping(tableName = "ST10R", sourceField = "压装压力")
    private Float L001_ST10R_006;
    @TableFieldMapping(tableName = "ST10R", sourceField = "压装位移")
    private Float L001_ST10R_007;
    @TableFieldMapping(tableName = "ST10R", sourceField = "压装结果")
    private Integer L001_ST10R_008;
    @TableFieldMapping(tableName = "ST10R", sourceField = "螺丝一扭力")
    private Float L001_ST10R_009;
    @TableFieldMapping(tableName = "ST10R", sourceField = "螺丝一角度")
    private Float L001_ST10R_010;
    @TableFieldMapping(tableName = "ST10R", sourceField = "螺丝二扭力")
    private Float L001_ST10R_011;
    @TableFieldMapping(tableName = "ST10R", sourceField = "螺丝二角度")
    private Float L001_ST10R_012;
    @TableFieldMapping(tableName = "ST10R", sourceField = "位移")
    private Float L001_ST10R_013;
    @TableFieldMapping(tableName = "ST10R", sourceField = "周期")
    private Float L001_ST10R_014;
    @TableFieldMapping(tableName = "ST10R", sourceField = "FT")
    private String L001_ST10R_015;
    @TableFieldMapping(tableName = "ST10R", sourceField = "RT")
    private Integer L001_ST10R_016;
    @TableFieldMapping(tableName = "ST10R", sourceField = "生产日期")
    private String L001_ST10R_017;

    // ST20L Station Data
    @TableFieldMapping(tableName = "ST20L", sourceField = "总成")
    private Integer L001_ST20L_001;
    @TableFieldMapping(tableName = "ST20L", sourceField = "压装一压力")
    private Float L001_ST20L_002;
    @TableFieldMapping(tableName = "ST20L", sourceField = "压装一位移")
    private Float L001_ST20L_003;
    @TableFieldMapping(tableName = "ST20L", sourceField = "压装二压力")
    private Float L001_ST20L_004;
    @TableFieldMapping(tableName = "ST20L", sourceField = "压装二位移")
    private Float L001_ST20L_005;
    @TableFieldMapping(tableName = "ST20L", sourceField = "周期")
    private Float L001_ST20L_006;
    @TableFieldMapping(tableName = "ST20L", sourceField = "FT")
    private String L001_ST20L_007;
    @TableFieldMapping(tableName = "ST20L", sourceField = "RT")
    private Integer L001_ST20L_008;
    @TableFieldMapping(tableName = "ST20L", sourceField = "生产日期")
    private String L001_ST20L_009;

    // ST20R Station Data
    @TableFieldMapping(tableName = "ST20R", sourceField = "总成")
    private Integer L001_ST20R_001;
    @TableFieldMapping(tableName = "ST20R", sourceField = "压装压力")
    private Float L001_ST20R_002;
    @TableFieldMapping(tableName = "ST20R", sourceField = "压装位移")
    private Float L001_ST20R_003;
    @TableFieldMapping(tableName = "ST20R", sourceField = "视觉结果")
    private Integer L001_ST20R_004;
    @TableFieldMapping(tableName = "ST20R", sourceField = "周期")
    private Float L001_ST20R_005;
    @TableFieldMapping(tableName = "ST20R", sourceField = "FT")
    private String L001_ST20R_006;
    @TableFieldMapping(tableName = "ST20R", sourceField = "RT")
    private Integer L001_ST20R_007;
    @TableFieldMapping(tableName = "ST20R", sourceField = "生产日期")
    private String L001_ST20R_008;

    // ST30 Station Data
    @TableFieldMapping(tableName = "ST30", sourceField = "总成")
    private Integer L001_ST30_001;
    @TableFieldMapping(tableName = "ST30", sourceField = "螺丝一角度")
    private Float L001_ST30_002;
    @TableFieldMapping(tableName = "ST30", sourceField = "螺丝一扭力")
    private Float L001_ST30_003;
    @TableFieldMapping(tableName = "ST30", sourceField = "螺丝二角度")
    private Float L001_ST30_004;
    @TableFieldMapping(tableName = "ST30", sourceField = "螺丝二扭力")
    private Float L001_ST30_005;
    @TableFieldMapping(tableName = "ST30", sourceField = "周期")
    private Float L001_ST30_006;
    @TableFieldMapping(tableName = "ST30", sourceField = "FT")
    private String L001_ST30_007;
    @TableFieldMapping(tableName = "ST30", sourceField = "RT")
    private Integer L001_ST30_008;
    @TableFieldMapping(tableName = "ST30", sourceField = "生产日期")
    private String L001_ST30_009;

    // ST40L Station Data
    @TableFieldMapping(tableName = "ST40L", sourceField = "功率")
    private Float L001_ST40L_001;
    @TableFieldMapping(tableName = "ST40L", sourceField = "时间")
    private Float L001_ST40L_002;
    @TableFieldMapping(tableName = "ST40L", sourceField = "总成")
    private Integer L001_ST40L_003;
    @TableFieldMapping(tableName = "ST40L", sourceField = "周期")
    private Float L001_ST40L_004;
    @TableFieldMapping(tableName = "ST40L", sourceField = "FT")
    private String L001_ST40L_005;
    @TableFieldMapping(tableName = "ST40L", sourceField = "RT")
    private Integer L001_ST40L_006;
    @TableFieldMapping(tableName = "ST40L", sourceField = "生产日期")
    private String L001_ST40L_007;

    // ST40R Station Data
    @TableFieldMapping(tableName = "ST40R", sourceField = "功率")
    private Float L001_ST40R_001;
    @TableFieldMapping(tableName = "ST40R", sourceField = "时间")
    private Float L001_ST40R_002;
    @TableFieldMapping(tableName = "ST40R", sourceField = "总成")
    private Integer L001_ST40R_003;
    @TableFieldMapping(tableName = "ST40R", sourceField = "窜动值")
    private Float L001_ST40R_004;
    @TableFieldMapping(tableName = "ST40R", sourceField = "周期")
    private Float L001_ST40R_005;
    @TableFieldMapping(tableName = "ST40R", sourceField = "FT")
    private String L001_ST40R_006;
    @TableFieldMapping(tableName = "ST40R", sourceField = "RT")
    private Integer L001_ST40R_007;
    @TableFieldMapping(tableName = "ST40R", sourceField = "生产日期")
    private String L001_ST40R_008;

    // ST50 Station Data
    @TableFieldMapping(tableName = "ST50", sourceField = "总成")
    private Integer L001_ST50_001;
    @TableFieldMapping(tableName = "ST50", sourceField = "压装压力")
    private Float L001_ST50_002;
    @TableFieldMapping(tableName = "ST50", sourceField = "泄漏值")
    private Float L001_ST50_003;
    @TableFieldMapping(tableName = "ST50", sourceField = "泄漏压力")
    private Float L001_ST50_004;
    @TableFieldMapping(tableName = "ST50", sourceField = "周期")
    private Float L001_ST50_005;
    @TableFieldMapping(tableName = "ST50", sourceField = "FT")
    private String L001_ST50_006;
    @TableFieldMapping(tableName = "ST50", sourceField = "RT")
    private Integer L001_ST50_007;
    @TableFieldMapping(tableName = "ST50", sourceField = "生产日期")
    private String L001_ST50_008;

    // ST60 Station Data
    @TableFieldMapping(tableName = "ST60", sourceField = "总成")
    private Integer L001_ST60_001;
    @TableFieldMapping(tableName = "ST60", sourceField = "周期")
    private Float L001_ST60_002;
    @TableFieldMapping(tableName = "ST60", sourceField = "FT")
    private String L001_ST60_003;
    @TableFieldMapping(tableName = "ST60", sourceField = "RT")
    private Integer L001_ST60_004;
    @TableFieldMapping(tableName = "ST60", sourceField = "生产日期")
    private String L001_ST60_005;

    // ST70 Station Data
    @TableFieldMapping(tableName = "ST70", sourceField = "总成")
    private Integer L001_ST70_001;
    @TableFieldMapping(tableName = "ST70", sourceField = "工位")
    private String L001_ST70_002;
    @TableFieldMapping(tableName = "ST70", sourceField = "芯片ID")
    private String L001_ST70_003;
    @TableFieldMapping(tableName = "ST70", sourceField = "机械行程")
    private Float L001_ST70_004;
    @TableFieldMapping(tableName = "ST70", sourceField = "编程角度一")
    private Float L001_ST70_005;
    @TableFieldMapping(tableName = "ST70", sourceField = "编程角度二")
    private Float L001_ST70_006;
    @TableFieldMapping(tableName = "ST70", sourceField = "编程角度三")
    private Float L001_ST70_007;
    @TableFieldMapping(tableName = "ST70", sourceField = "编程角度四")
    private Float L001_ST70_008;
    @TableFieldMapping(tableName = "ST70", sourceField = "编程角度五")
    private Float L001_ST70_009;
    @TableFieldMapping(tableName = "ST70", sourceField = "编程结果")
    private Integer L001_ST70_010;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测角度一")
    private Float L001_ST70_011;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测角度二")
    private Float L001_ST70_012;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测角度三")
    private Float L001_ST70_013;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测角度四")
    private Float L001_ST70_014;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测角度五")
    private Float L001_ST70_015;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测电压一")
    private Float L001_ST70_016;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测电压二")
    private Float L001_ST70_017;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测电压三")
    private Float L001_ST70_018;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测电压四")
    private Float L001_ST70_019;
    @TableFieldMapping(tableName = "ST70", sourceField = "检测电压五")
    private Float L001_ST70_020;
    @TableFieldMapping(tableName = "ST70", sourceField = "PTC编程角度")
    private Float L001_ST70_021;
    @TableFieldMapping(tableName = "ST70", sourceField = "响应时间一")
    private Float L001_ST70_022;
    @TableFieldMapping(tableName = "ST70", sourceField = "响应时间二")
    private Float L001_ST70_023;
    @TableFieldMapping(tableName = "ST70", sourceField = "响应时间三")
    private Float L001_ST70_024;
    @TableFieldMapping(tableName = "ST70", sourceField = "打开测试电压")
    private Float L001_ST70_025;
    @TableFieldMapping(tableName = "ST70", sourceField = "全开测试电压")
    private Float L001_ST70_026;
    @TableFieldMapping(tableName = "ST70", sourceField = "周期")
    private Float L001_ST70_027;
    @TableFieldMapping(tableName = "ST70", sourceField = "FT")
    private String L001_ST70_028;
    @TableFieldMapping(tableName = "ST70", sourceField = "RT")
    private Integer L001_ST70_029;
    @TableFieldMapping(tableName = "ST70", sourceField = "生产日期")
    private String L001_ST70_030;

    // ST80L Station Data
    @TableFieldMapping(tableName = "ST80L", sourceField = "总成")
    private Integer L001_ST80L_001;
    @TableFieldMapping(tableName = "ST80L", sourceField = "压装压力")
    private Float L001_ST80L_002;
    @TableFieldMapping(tableName = "ST80L", sourceField = "压装位移")
    private Float L001_ST80L_003;
    @TableFieldMapping(tableName = "ST80L", sourceField = "周期")
    private Float L001_ST80L_004;
    @TableFieldMapping(tableName = "ST80L", sourceField = "FT")
    private String L001_ST80L_005;
    @TableFieldMapping(tableName = "ST80L", sourceField = "RT")
    private Integer L001_ST80L_006;
    @TableFieldMapping(tableName = "ST80L", sourceField = "生产日期")
    private String L001_ST80L_007;

    // ST80R Station Data
    @TableFieldMapping(tableName = "ST80R", sourceField = "总成")
    private Integer L001_ST80R_001;
    @TableFieldMapping(tableName = "ST80R", sourceField = "泄漏结果")
    private Integer L001_ST80R_002;
    @TableFieldMapping(tableName = "ST80R", sourceField = "泄漏量")
    private Float L001_ST80R_003;
    @TableFieldMapping(tableName = "ST80R", sourceField = "电阻值1")
    private String L001_ST80R_004;
    @TableFieldMapping(tableName = "ST80R", sourceField = "电阻值2")
    private String L001_ST80R_005;
    @TableFieldMapping(tableName = "ST80R", sourceField = "泄漏压力")
    private Float L001_ST80R_006;
    @TableFieldMapping(tableName = "ST80R", sourceField = "流量结果")
    private Integer L001_ST80R_007;
    @TableFieldMapping(tableName = "ST80R", sourceField = "流量")
    private Float L001_ST80R_008;
    @TableFieldMapping(tableName = "ST80R", sourceField = "流量压力")
    private Float L001_ST80R_009;
    @TableFieldMapping(tableName = "ST80R", sourceField = "打标内容")
    private String L001_ST80R_010;
    @TableFieldMapping(tableName = "ST80R", sourceField = "0位电压")
    private Float L001_ST80R_011;
    @TableFieldMapping(tableName = "ST80R", sourceField = "满位电压")
    private Float L001_ST80R_012;
    @TableFieldMapping(tableName = "ST80R", sourceField = "打开电压")
    private Float L001_ST80R_013;
    @TableFieldMapping(tableName = "ST80R", sourceField = "连续性")
    private Integer L001_ST80R_014;
    @TableFieldMapping(tableName = "ST80R", sourceField = "周期")
    private Float L001_ST80R_015;
    @TableFieldMapping(tableName = "ST80R", sourceField = "FT")
    private String L001_ST80R_016;
    @TableFieldMapping(tableName = "ST80R", sourceField = "RT")
    private Integer L001_ST80R_017;
    @TableFieldMapping(tableName = "ST80R", sourceField = "生产日期")
    private String L001_ST80R_018;


    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface TableFieldMapping {
        String tableName();  // e.g., "ST30", "ST40R"

        String sourceField(); // e.g., "总成", "功率"
    }


    public long getL001_ID() {
        return L001_ID;
    }

    public void setL001_ID(long l001_ID) {
        L001_ID = l001_ID;
    }

    public String getPRO_CODE() {
        return PRO_CODE;
    }

    public void setPRO_CODE(String PRO_CODE) {
        this.PRO_CODE = PRO_CODE;
    }

    public Integer getL001_ST00_001() {
        return L001_ST00_001;
    }

    public void setL001_ST00_001(Integer l001_ST00_001) {
        L001_ST00_001 = l001_ST00_001;
    }

    public Float getL001_ST00_002() {
        return L001_ST00_002;
    }

    public void setL001_ST00_002(Float l001_ST00_002) {
        L001_ST00_002 = l001_ST00_002;
    }

    public Float getL001_ST00_003() {
        return L001_ST00_003;
    }

    public void setL001_ST00_003(Float l001_ST00_003) {
        L001_ST00_003 = l001_ST00_003;
    }

    public Float getL001_ST00_004() {
        return L001_ST00_004;
    }

    public void setL001_ST00_004(Float l001_ST00_004) {
        L001_ST00_004 = l001_ST00_004;
    }

    public String getL001_ST00_005() {
        return L001_ST00_005;
    }

    public void setL001_ST00_005(String l001_ST00_005) {
        L001_ST00_005 = l001_ST00_005;
    }

    public Integer getL001_ST00_006() {
        return L001_ST00_006;
    }

    public void setL001_ST00_006(Integer l001_ST00_006) {
        L001_ST00_006 = l001_ST00_006;
    }

    public String getL001_ST00_007() {
        return L001_ST00_007;
    }

    public void setL001_ST00_007(String l001_ST00_007) {
        L001_ST00_007 = l001_ST00_007;
    }

    public Integer getL001_ST10R_001() {
        return L001_ST10R_001;
    }

    public void setL001_ST10R_001(Integer l001_ST10R_001) {
        L001_ST10R_001 = l001_ST10R_001;
    }

    public String getL001_ST10R_002() {
        return L001_ST10R_002;
    }

    public void setL001_ST10R_002(String l001_ST10R_002) {
        L001_ST10R_002 = l001_ST10R_002;
    }

    public String getL001_ST10R_003() {
        return L001_ST10R_003;
    }

    public void setL001_ST10R_003(String l001_ST10R_003) {
        L001_ST10R_003 = l001_ST10R_003;
    }

    public Float getL001_ST10R_004() {
        return L001_ST10R_004;
    }

    public void setL001_ST10R_004(Float l001_ST10R_004) {
        L001_ST10R_004 = l001_ST10R_004;
    }

    public Float getL001_ST10R_005() {
        return L001_ST10R_005;
    }

    public void setL001_ST10R_005(Float l001_ST10R_005) {
        L001_ST10R_005 = l001_ST10R_005;
    }

    public Float getL001_ST10R_006() {
        return L001_ST10R_006;
    }

    public void setL001_ST10R_006(Float l001_ST10R_006) {
        L001_ST10R_006 = l001_ST10R_006;
    }

    public Float getL001_ST10R_007() {
        return L001_ST10R_007;
    }

    public void setL001_ST10R_007(Float l001_ST10R_007) {
        L001_ST10R_007 = l001_ST10R_007;
    }

    public Integer getL001_ST10R_008() {
        return L001_ST10R_008;
    }

    public void setL001_ST10R_008(Integer l001_ST10R_008) {
        L001_ST10R_008 = l001_ST10R_008;
    }

    public Float getL001_ST10R_009() {
        return L001_ST10R_009;
    }

    public void setL001_ST10R_009(Float l001_ST10R_009) {
        L001_ST10R_009 = l001_ST10R_009;
    }

    public Float getL001_ST10R_010() {
        return L001_ST10R_010;
    }

    public void setL001_ST10R_010(Float l001_ST10R_010) {
        L001_ST10R_010 = l001_ST10R_010;
    }

    public Float getL001_ST10R_011() {
        return L001_ST10R_011;
    }

    public void setL001_ST10R_011(Float l001_ST10R_011) {
        L001_ST10R_011 = l001_ST10R_011;
    }

    public Float getL001_ST10R_012() {
        return L001_ST10R_012;
    }

    public void setL001_ST10R_012(Float l001_ST10R_012) {
        L001_ST10R_012 = l001_ST10R_012;
    }

    public Float getL001_ST10R_013() {
        return L001_ST10R_013;
    }

    public void setL001_ST10R_013(Float l001_ST10R_013) {
        L001_ST10R_013 = l001_ST10R_013;
    }

    public Float getL001_ST10R_014() {
        return L001_ST10R_014;
    }

    public void setL001_ST10R_014(Float l001_ST10R_014) {
        L001_ST10R_014 = l001_ST10R_014;
    }

    public String getL001_ST10R_015() {
        return L001_ST10R_015;
    }

    public void setL001_ST10R_015(String l001_ST10R_015) {
        L001_ST10R_015 = l001_ST10R_015;
    }

    public Integer getL001_ST10R_016() {
        return L001_ST10R_016;
    }

    public void setL001_ST10R_016(Integer l001_ST10R_016) {
        L001_ST10R_016 = l001_ST10R_016;
    }

    public String getL001_ST10R_017() {
        return L001_ST10R_017;
    }

    public void setL001_ST10R_017(String l001_ST10R_017) {
        L001_ST10R_017 = l001_ST10R_017;
    }

    public Integer getL001_ST20L_001() {
        return L001_ST20L_001;
    }

    public void setL001_ST20L_001(Integer l001_ST20L_001) {
        L001_ST20L_001 = l001_ST20L_001;
    }

    public Float getL001_ST20L_002() {
        return L001_ST20L_002;
    }

    public void setL001_ST20L_002(Float l001_ST20L_002) {
        L001_ST20L_002 = l001_ST20L_002;
    }

    public Float getL001_ST20L_003() {
        return L001_ST20L_003;
    }

    public void setL001_ST20L_003(Float l001_ST20L_003) {
        L001_ST20L_003 = l001_ST20L_003;
    }

    public Float getL001_ST20L_004() {
        return L001_ST20L_004;
    }

    public void setL001_ST20L_004(Float l001_ST20L_004) {
        L001_ST20L_004 = l001_ST20L_004;
    }

    public Float getL001_ST20L_005() {
        return L001_ST20L_005;
    }

    public void setL001_ST20L_005(Float l001_ST20L_005) {
        L001_ST20L_005 = l001_ST20L_005;
    }

    public Float getL001_ST20L_006() {
        return L001_ST20L_006;
    }

    public void setL001_ST20L_006(Float l001_ST20L_006) {
        L001_ST20L_006 = l001_ST20L_006;
    }

    public String getL001_ST20L_007() {
        return L001_ST20L_007;
    }

    public void setL001_ST20L_007(String l001_ST20L_007) {
        L001_ST20L_007 = l001_ST20L_007;
    }

    public Integer getL001_ST20L_008() {
        return L001_ST20L_008;
    }

    public void setL001_ST20L_008(Integer l001_ST20L_008) {
        L001_ST20L_008 = l001_ST20L_008;
    }

    public String getL001_ST20L_009() {
        return L001_ST20L_009;
    }

    public void setL001_ST20L_009(String l001_ST20L_009) {
        L001_ST20L_009 = l001_ST20L_009;
    }

    public Integer getL001_ST20R_001() {
        return L001_ST20R_001;
    }

    public void setL001_ST20R_001(Integer l001_ST20R_001) {
        L001_ST20R_001 = l001_ST20R_001;
    }

    public Float getL001_ST20R_002() {
        return L001_ST20R_002;
    }

    public void setL001_ST20R_002(Float l001_ST20R_002) {
        L001_ST20R_002 = l001_ST20R_002;
    }

    public Float getL001_ST20R_003() {
        return L001_ST20R_003;
    }

    public void setL001_ST20R_003(Float l001_ST20R_003) {
        L001_ST20R_003 = l001_ST20R_003;
    }

    public Integer getL001_ST20R_004() {
        return L001_ST20R_004;
    }

    public void setL001_ST20R_004(Integer l001_ST20R_004) {
        L001_ST20R_004 = l001_ST20R_004;
    }

    public Float getL001_ST20R_005() {
        return L001_ST20R_005;
    }

    public void setL001_ST20R_005(Float l001_ST20R_005) {
        L001_ST20R_005 = l001_ST20R_005;
    }

    public String getL001_ST20R_006() {
        return L001_ST20R_006;
    }

    public void setL001_ST20R_006(String l001_ST20R_006) {
        L001_ST20R_006 = l001_ST20R_006;
    }

    public Integer getL001_ST20R_007() {
        return L001_ST20R_007;
    }

    public void setL001_ST20R_007(Integer l001_ST20R_007) {
        L001_ST20R_007 = l001_ST20R_007;
    }

    public String getL001_ST20R_008() {
        return L001_ST20R_008;
    }

    public void setL001_ST20R_008(String l001_ST20R_008) {
        L001_ST20R_008 = l001_ST20R_008;
    }

    public Integer getL001_ST30_001() {
        return L001_ST30_001;
    }

    public void setL001_ST30_001(Integer l001_ST30_001) {
        L001_ST30_001 = l001_ST30_001;
    }

    public Float getL001_ST30_002() {
        return L001_ST30_002;
    }

    public void setL001_ST30_002(Float l001_ST30_002) {
        L001_ST30_002 = l001_ST30_002;
    }

    public Float getL001_ST30_003() {
        return L001_ST30_003;
    }

    public void setL001_ST30_003(Float l001_ST30_003) {
        L001_ST30_003 = l001_ST30_003;
    }

    public Float getL001_ST30_004() {
        return L001_ST30_004;
    }

    public void setL001_ST30_004(Float l001_ST30_004) {
        L001_ST30_004 = l001_ST30_004;
    }

    public Float getL001_ST30_005() {
        return L001_ST30_005;
    }

    public void setL001_ST30_005(Float l001_ST30_005) {
        L001_ST30_005 = l001_ST30_005;
    }

    public Float getL001_ST30_006() {
        return L001_ST30_006;
    }

    public void setL001_ST30_006(Float l001_ST30_006) {
        L001_ST30_006 = l001_ST30_006;
    }

    public String getL001_ST30_007() {
        return L001_ST30_007;
    }

    public void setL001_ST30_007(String l001_ST30_007) {
        L001_ST30_007 = l001_ST30_007;
    }

    public Integer getL001_ST30_008() {
        return L001_ST30_008;
    }

    public void setL001_ST30_008(Integer l001_ST30_008) {
        L001_ST30_008 = l001_ST30_008;
    }

    public String getL001_ST30_009() {
        return L001_ST30_009;
    }

    public void setL001_ST30_009(String l001_ST30_009) {
        L001_ST30_009 = l001_ST30_009;
    }

    public Float getL001_ST40L_001() {
        return L001_ST40L_001;
    }

    public void setL001_ST40L_001(Float l001_ST40L_001) {
        L001_ST40L_001 = l001_ST40L_001;
    }

    public Float getL001_ST40L_002() {
        return L001_ST40L_002;
    }

    public void setL001_ST40L_002(Float l001_ST40L_002) {
        L001_ST40L_002 = l001_ST40L_002;
    }

    public Integer getL001_ST40L_003() {
        return L001_ST40L_003;
    }

    public void setL001_ST40L_003(Integer l001_ST40L_003) {
        L001_ST40L_003 = l001_ST40L_003;
    }

    public Float getL001_ST40L_004() {
        return L001_ST40L_004;
    }

    public void setL001_ST40L_004(Float l001_ST40L_004) {
        L001_ST40L_004 = l001_ST40L_004;
    }

    public String getL001_ST40L_005() {
        return L001_ST40L_005;
    }

    public void setL001_ST40L_005(String l001_ST40L_005) {
        L001_ST40L_005 = l001_ST40L_005;
    }

    public Integer getL001_ST40L_006() {
        return L001_ST40L_006;
    }

    public void setL001_ST40L_006(Integer l001_ST40L_006) {
        L001_ST40L_006 = l001_ST40L_006;
    }

    public String getL001_ST40L_007() {
        return L001_ST40L_007;
    }

    public void setL001_ST40L_007(String l001_ST40L_007) {
        L001_ST40L_007 = l001_ST40L_007;
    }

    public Float getL001_ST40R_001() {
        return L001_ST40R_001;
    }

    public void setL001_ST40R_001(Float l001_ST40R_001) {
        L001_ST40R_001 = l001_ST40R_001;
    }

    public Float getL001_ST40R_002() {
        return L001_ST40R_002;
    }

    public void setL001_ST40R_002(Float l001_ST40R_002) {
        L001_ST40R_002 = l001_ST40R_002;
    }

    public Integer getL001_ST40R_003() {
        return L001_ST40R_003;
    }

    public void setL001_ST40R_003(Integer l001_ST40R_003) {
        L001_ST40R_003 = l001_ST40R_003;
    }

    public Float getL001_ST40R_004() {
        return L001_ST40R_004;
    }

    public void setL001_ST40R_004(Float l001_ST40R_004) {
        L001_ST40R_004 = l001_ST40R_004;
    }

    public Float getL001_ST40R_005() {
        return L001_ST40R_005;
    }

    public void setL001_ST40R_005(Float l001_ST40R_005) {
        L001_ST40R_005 = l001_ST40R_005;
    }

    public String getL001_ST40R_006() {
        return L001_ST40R_006;
    }

    public void setL001_ST40R_006(String l001_ST40R_006) {
        L001_ST40R_006 = l001_ST40R_006;
    }

    public Integer getL001_ST40R_007() {
        return L001_ST40R_007;
    }

    public void setL001_ST40R_007(Integer l001_ST40R_007) {
        L001_ST40R_007 = l001_ST40R_007;
    }

    public String getL001_ST40R_008() {
        return L001_ST40R_008;
    }

    public void setL001_ST40R_008(String l001_ST40R_008) {
        L001_ST40R_008 = l001_ST40R_008;
    }

    public Integer getL001_ST50_001() {
        return L001_ST50_001;
    }

    public void setL001_ST50_001(Integer l001_ST50_001) {
        L001_ST50_001 = l001_ST50_001;
    }

    public Float getL001_ST50_002() {
        return L001_ST50_002;
    }

    public void setL001_ST50_002(Float l001_ST50_002) {
        L001_ST50_002 = l001_ST50_002;
    }

    public Float getL001_ST50_003() {
        return L001_ST50_003;
    }

    public void setL001_ST50_003(Float l001_ST50_003) {
        L001_ST50_003 = l001_ST50_003;
    }

    public Float getL001_ST50_004() {
        return L001_ST50_004;
    }

    public void setL001_ST50_004(Float l001_ST50_004) {
        L001_ST50_004 = l001_ST50_004;
    }

    public Float getL001_ST50_005() {
        return L001_ST50_005;
    }

    public void setL001_ST50_005(Float l001_ST50_005) {
        L001_ST50_005 = l001_ST50_005;
    }

    public String getL001_ST50_006() {
        return L001_ST50_006;
    }

    public void setL001_ST50_006(String l001_ST50_006) {
        L001_ST50_006 = l001_ST50_006;
    }

    public Integer getL001_ST50_007() {
        return L001_ST50_007;
    }

    public void setL001_ST50_007(Integer l001_ST50_007) {
        L001_ST50_007 = l001_ST50_007;
    }

    public String getL001_ST50_008() {
        return L001_ST50_008;
    }

    public void setL001_ST50_008(String l001_ST50_008) {
        L001_ST50_008 = l001_ST50_008;
    }

    public Integer getL001_ST60_001() {
        return L001_ST60_001;
    }

    public void setL001_ST60_001(Integer l001_ST60_001) {
        L001_ST60_001 = l001_ST60_001;
    }

    public Float getL001_ST60_002() {
        return L001_ST60_002;
    }

    public void setL001_ST60_002(Float l001_ST60_002) {
        L001_ST60_002 = l001_ST60_002;
    }

    public String getL001_ST60_003() {
        return L001_ST60_003;
    }

    public void setL001_ST60_003(String l001_ST60_003) {
        L001_ST60_003 = l001_ST60_003;
    }

    public Integer getL001_ST60_004() {
        return L001_ST60_004;
    }

    public void setL001_ST60_004(Integer l001_ST60_004) {
        L001_ST60_004 = l001_ST60_004;
    }

    public String getL001_ST60_005() {
        return L001_ST60_005;
    }

    public void setL001_ST60_005(String l001_ST60_005) {
        L001_ST60_005 = l001_ST60_005;
    }

    public Integer getL001_ST70_001() {
        return L001_ST70_001;
    }

    public void setL001_ST70_001(Integer l001_ST70_001) {
        L001_ST70_001 = l001_ST70_001;
    }

    public String getL001_ST70_002() {
        return L001_ST70_002;
    }

    public void setL001_ST70_002(String l001_ST70_002) {
        L001_ST70_002 = l001_ST70_002;
    }

    public String getL001_ST70_003() {
        return L001_ST70_003;
    }

    public void setL001_ST70_003(String l001_ST70_003) {
        L001_ST70_003 = l001_ST70_003;
    }

    public Float getL001_ST70_004() {
        return L001_ST70_004;
    }

    public void setL001_ST70_004(Float l001_ST70_004) {
        L001_ST70_004 = l001_ST70_004;
    }

    public Float getL001_ST70_005() {
        return L001_ST70_005;
    }

    public void setL001_ST70_005(Float l001_ST70_005) {
        L001_ST70_005 = l001_ST70_005;
    }

    public Float getL001_ST70_006() {
        return L001_ST70_006;
    }

    public void setL001_ST70_006(Float l001_ST70_006) {
        L001_ST70_006 = l001_ST70_006;
    }

    public Float getL001_ST70_007() {
        return L001_ST70_007;
    }

    public void setL001_ST70_007(Float l001_ST70_007) {
        L001_ST70_007 = l001_ST70_007;
    }

    public Float getL001_ST70_008() {
        return L001_ST70_008;
    }

    public void setL001_ST70_008(Float l001_ST70_008) {
        L001_ST70_008 = l001_ST70_008;
    }

    public Float getL001_ST70_009() {
        return L001_ST70_009;
    }

    public void setL001_ST70_009(Float l001_ST70_009) {
        L001_ST70_009 = l001_ST70_009;
    }

    public Integer getL001_ST70_010() {
        return L001_ST70_010;
    }

    public void setL001_ST70_010(Integer l001_ST70_010) {
        L001_ST70_010 = l001_ST70_010;
    }

    public Float getL001_ST70_011() {
        return L001_ST70_011;
    }

    public void setL001_ST70_011(Float l001_ST70_011) {
        L001_ST70_011 = l001_ST70_011;
    }

    public Float getL001_ST70_012() {
        return L001_ST70_012;
    }

    public void setL001_ST70_012(Float l001_ST70_012) {
        L001_ST70_012 = l001_ST70_012;
    }

    public Float getL001_ST70_013() {
        return L001_ST70_013;
    }

    public void setL001_ST70_013(Float l001_ST70_013) {
        L001_ST70_013 = l001_ST70_013;
    }

    public Float getL001_ST70_014() {
        return L001_ST70_014;
    }

    public void setL001_ST70_014(Float l001_ST70_014) {
        L001_ST70_014 = l001_ST70_014;
    }

    public Float getL001_ST70_015() {
        return L001_ST70_015;
    }

    public void setL001_ST70_015(Float l001_ST70_015) {
        L001_ST70_015 = l001_ST70_015;
    }

    public Float getL001_ST70_016() {
        return L001_ST70_016;
    }

    public void setL001_ST70_016(Float l001_ST70_016) {
        L001_ST70_016 = l001_ST70_016;
    }

    public Float getL001_ST70_017() {
        return L001_ST70_017;
    }

    public void setL001_ST70_017(Float l001_ST70_017) {
        L001_ST70_017 = l001_ST70_017;
    }

    public Float getL001_ST70_018() {
        return L001_ST70_018;
    }

    public void setL001_ST70_018(Float l001_ST70_018) {
        L001_ST70_018 = l001_ST70_018;
    }

    public Float getL001_ST70_019() {
        return L001_ST70_019;
    }

    public void setL001_ST70_019(Float l001_ST70_019) {
        L001_ST70_019 = l001_ST70_019;
    }

    public Float getL001_ST70_020() {
        return L001_ST70_020;
    }

    public void setL001_ST70_020(Float l001_ST70_020) {
        L001_ST70_020 = l001_ST70_020;
    }

    public Float getL001_ST70_021() {
        return L001_ST70_021;
    }

    public void setL001_ST70_021(Float l001_ST70_021) {
        L001_ST70_021 = l001_ST70_021;
    }

    public Float getL001_ST70_022() {
        return L001_ST70_022;
    }

    public void setL001_ST70_022(Float l001_ST70_022) {
        L001_ST70_022 = l001_ST70_022;
    }

    public Float getL001_ST70_023() {
        return L001_ST70_023;
    }

    public void setL001_ST70_023(Float l001_ST70_023) {
        L001_ST70_023 = l001_ST70_023;
    }

    public Float getL001_ST70_024() {
        return L001_ST70_024;
    }

    public void setL001_ST70_024(Float l001_ST70_024) {
        L001_ST70_024 = l001_ST70_024;
    }

    public Float getL001_ST70_025() {
        return L001_ST70_025;
    }

    public void setL001_ST70_025(Float l001_ST70_025) {
        L001_ST70_025 = l001_ST70_025;
    }

    public Float getL001_ST70_026() {
        return L001_ST70_026;
    }

    public void setL001_ST70_026(Float l001_ST70_026) {
        L001_ST70_026 = l001_ST70_026;
    }

    public Float getL001_ST70_027() {
        return L001_ST70_027;
    }

    public void setL001_ST70_027(Float l001_ST70_027) {
        L001_ST70_027 = l001_ST70_027;
    }

    public String getL001_ST70_028() {
        return L001_ST70_028;
    }

    public void setL001_ST70_028(String l001_ST70_028) {
        L001_ST70_028 = l001_ST70_028;
    }

    public Integer getL001_ST70_029() {
        return L001_ST70_029;
    }

    public void setL001_ST70_029(Integer l001_ST70_029) {
        L001_ST70_029 = l001_ST70_029;
    }

    public String getL001_ST70_030() {
        return L001_ST70_030;
    }

    public void setL001_ST70_030(String l001_ST70_030) {
        L001_ST70_030 = l001_ST70_030;
    }

    public Integer getL001_ST80L_001() {
        return L001_ST80L_001;
    }

    public void setL001_ST80L_001(Integer l001_ST80L_001) {
        L001_ST80L_001 = l001_ST80L_001;
    }

    public Float getL001_ST80L_002() {
        return L001_ST80L_002;
    }

    public void setL001_ST80L_002(Float l001_ST80L_002) {
        L001_ST80L_002 = l001_ST80L_002;
    }

    public Float getL001_ST80L_003() {
        return L001_ST80L_003;
    }

    public void setL001_ST80L_003(Float l001_ST80L_003) {
        L001_ST80L_003 = l001_ST80L_003;
    }

    public Float getL001_ST80L_004() {
        return L001_ST80L_004;
    }

    public void setL001_ST80L_004(Float l001_ST80L_004) {
        L001_ST80L_004 = l001_ST80L_004;
    }

    public String getL001_ST80L_005() {
        return L001_ST80L_005;
    }

    public void setL001_ST80L_005(String l001_ST80L_005) {
        L001_ST80L_005 = l001_ST80L_005;
    }

    public Integer getL001_ST80L_006() {
        return L001_ST80L_006;
    }

    public void setL001_ST80L_006(Integer l001_ST80L_006) {
        L001_ST80L_006 = l001_ST80L_006;
    }

    public String getL001_ST80L_007() {
        return L001_ST80L_007;
    }

    public void setL001_ST80L_007(String l001_ST80L_007) {
        L001_ST80L_007 = l001_ST80L_007;
    }

    public Integer getL001_ST80R_001() {
        return L001_ST80R_001;
    }

    public void setL001_ST80R_001(Integer l001_ST80R_001) {
        L001_ST80R_001 = l001_ST80R_001;
    }

    public Integer getL001_ST80R_002() {
        return L001_ST80R_002;
    }

    public void setL001_ST80R_002(Integer l001_ST80R_002) {
        L001_ST80R_002 = l001_ST80R_002;
    }

    public Float getL001_ST80R_003() {
        return L001_ST80R_003;
    }

    public void setL001_ST80R_003(Float l001_ST80R_003) {
        L001_ST80R_003 = l001_ST80R_003;
    }

    public String getL001_ST80R_004() {
        return L001_ST80R_004;
    }

    public void setL001_ST80R_004(String l001_ST80R_004) {
        L001_ST80R_004 = l001_ST80R_004;
    }

    public String getL001_ST80R_005() {
        return L001_ST80R_005;
    }

    public void setL001_ST80R_005(String l001_ST80R_005) {
        L001_ST80R_005 = l001_ST80R_005;
    }

    public Float getL001_ST80R_006() {
        return L001_ST80R_006;
    }

    public void setL001_ST80R_006(Float l001_ST80R_006) {
        L001_ST80R_006 = l001_ST80R_006;
    }

    public Integer getL001_ST80R_007() {
        return L001_ST80R_007;
    }

    public void setL001_ST80R_007(Integer l001_ST80R_007) {
        L001_ST80R_007 = l001_ST80R_007;
    }

    public Float getL001_ST80R_008() {
        return L001_ST80R_008;
    }

    public void setL001_ST80R_008(Float l001_ST80R_008) {
        L001_ST80R_008 = l001_ST80R_008;
    }

    public Float getL001_ST80R_009() {
        return L001_ST80R_009;
    }

    public void setL001_ST80R_009(Float l001_ST80R_009) {
        L001_ST80R_009 = l001_ST80R_009;
    }

    public String getL001_ST80R_010() {
        return L001_ST80R_010;
    }

    public void setL001_ST80R_010(String l001_ST80R_010) {
        L001_ST80R_010 = l001_ST80R_010;
    }

    public Float getL001_ST80R_011() {
        return L001_ST80R_011;
    }

    public void setL001_ST80R_011(Float l001_ST80R_011) {
        L001_ST80R_011 = l001_ST80R_011;
    }

    public Float getL001_ST80R_012() {
        return L001_ST80R_012;
    }

    public void setL001_ST80R_012(Float l001_ST80R_012) {
        L001_ST80R_012 = l001_ST80R_012;
    }

    public Float getL001_ST80R_013() {
        return L001_ST80R_013;
    }

    public void setL001_ST80R_013(Float l001_ST80R_013) {
        L001_ST80R_013 = l001_ST80R_013;
    }

    public Integer getL001_ST80R_014() {
        return L001_ST80R_014;
    }

    public void setL001_ST80R_014(Integer l001_ST80R_014) {
        L001_ST80R_014 = l001_ST80R_014;
    }

    public Float getL001_ST80R_015() {
        return L001_ST80R_015;
    }

    public void setL001_ST80R_015(Float l001_ST80R_015) {
        L001_ST80R_015 = l001_ST80R_015;
    }

    public String getL001_ST80R_016() {
        return L001_ST80R_016;
    }

    public void setL001_ST80R_016(String l001_ST80R_016) {
        L001_ST80R_016 = l001_ST80R_016;
    }

    public Integer getL001_ST80R_017() {
        return L001_ST80R_017;
    }

    public void setL001_ST80R_017(Integer l001_ST80R_017) {
        L001_ST80R_017 = l001_ST80R_017;
    }

    public String getL001_ST80R_018() {
        return L001_ST80R_018;
    }

    public void setL001_ST80R_018(String l001_ST80R_018) {
        L001_ST80R_018 = l001_ST80R_018;
    }

    @Override
    public String toString() {
        return "MesClass4{" +
                "L001_ID=" + L001_ID +
                ", PRO_CODE='" + PRO_CODE + '\'' +
                ", PRO_Model='" + PRO_MODEL + '\'' +
                ", L001_ST00_001=" + L001_ST00_001 +
                ", L001_ST00_002=" + L001_ST00_002 +
                ", L001_ST00_003=" + L001_ST00_003 +
                ", L001_ST00_004=" + L001_ST00_004 +
                ", L001_ST00_005='" + L001_ST00_005 + '\'' +
                ", L001_ST00_006=" + L001_ST00_006 +
                ", L001_ST00_007='" + L001_ST00_007 + '\'' +
                ", L001_ST10R_001=" + L001_ST10R_001 +
                ", L001_ST10R_002='" + L001_ST10R_002 + '\'' +
                ", L001_ST10R_003='" + L001_ST10R_003 + '\'' +
                ", L001_ST10R_004=" + L001_ST10R_004 +
                ", L001_ST10R_005=" + L001_ST10R_005 +
                ", L001_ST10R_006=" + L001_ST10R_006 +
                ", L001_ST10R_007=" + L001_ST10R_007 +
                ", L001_ST10R_008=" + L001_ST10R_008 +
                ", L001_ST10R_009=" + L001_ST10R_009 +
                ", L001_ST10R_010=" + L001_ST10R_010 +
                ", L001_ST10R_011=" + L001_ST10R_011 +
                ", L001_ST10R_012=" + L001_ST10R_012 +
                ", L001_ST10R_013=" + L001_ST10R_013 +
                ", L001_ST10R_014=" + L001_ST10R_014 +
                ", L001_ST10R_015='" + L001_ST10R_015 + '\'' +
                ", L001_ST10R_016=" + L001_ST10R_016 +
                ", L001_ST10R_017='" + L001_ST10R_017 + '\'' +
                ", L001_ST20L_001=" + L001_ST20L_001 +
                ", L001_ST20L_002=" + L001_ST20L_002 +
                ", L001_ST20L_003=" + L001_ST20L_003 +
                ", L001_ST20L_004=" + L001_ST20L_004 +
                ", L001_ST20L_005=" + L001_ST20L_005 +
                ", L001_ST20L_006=" + L001_ST20L_006 +
                ", L001_ST20L_007='" + L001_ST20L_007 + '\'' +
                ", L001_ST20L_008=" + L001_ST20L_008 +
                ", L001_ST20L_009='" + L001_ST20L_009 + '\'' +
                ", L001_ST20R_001=" + L001_ST20R_001 +
                ", L001_ST20R_002=" + L001_ST20R_002 +
                ", L001_ST20R_003=" + L001_ST20R_003 +
                ", L001_ST20R_004=" + L001_ST20R_004 +
                ", L001_ST20R_005=" + L001_ST20R_005 +
                ", L001_ST20R_006='" + L001_ST20R_006 + '\'' +
                ", L001_ST20R_007=" + L001_ST20R_007 +
                ", L001_ST20R_008='" + L001_ST20R_008 + '\'' +
                ", L001_ST30_001=" + L001_ST30_001 +
                ", L001_ST30_002=" + L001_ST30_002 +
                ", L001_ST30_003=" + L001_ST30_003 +
                ", L001_ST30_004=" + L001_ST30_004 +
                ", L001_ST30_005=" + L001_ST30_005 +
                ", L001_ST30_006=" + L001_ST30_006 +
                ", L001_ST30_007='" + L001_ST30_007 + '\'' +
                ", L001_ST30_008=" + L001_ST30_008 +
                ", L001_ST30_009='" + L001_ST30_009 + '\'' +
                ", L001_ST40L_001=" + L001_ST40L_001 +
                ", L001_ST40L_002=" + L001_ST40L_002 +
                ", L001_ST40L_003=" + L001_ST40L_003 +
                ", L001_ST40L_004=" + L001_ST40L_004 +
                ", L001_ST40L_005='" + L001_ST40L_005 + '\'' +
                ", L001_ST40L_006=" + L001_ST40L_006 +
                ", L001_ST40L_007='" + L001_ST40L_007 + '\'' +
                ", L001_ST40R_001=" + L001_ST40R_001 +
                ", L001_ST40R_002=" + L001_ST40R_002 +
                ", L001_ST40R_003=" + L001_ST40R_003 +
                ", L001_ST40R_004=" + L001_ST40R_004 +
                ", L001_ST40R_005=" + L001_ST40R_005 +
                ", L001_ST40R_006='" + L001_ST40R_006 + '\'' +
                ", L001_ST40R_007=" + L001_ST40R_007 +
                ", L001_ST40R_008='" + L001_ST40R_008 + '\'' +
                ", L001_ST50_001=" + L001_ST50_001 +
                ", L001_ST50_002=" + L001_ST50_002 +
                ", L001_ST50_003=" + L001_ST50_003 +
                ", L001_ST50_004=" + L001_ST50_004 +
                ", L001_ST50_005=" + L001_ST50_005 +
                ", L001_ST50_006='" + L001_ST50_006 + '\'' +
                ", L001_ST50_007=" + L001_ST50_007 +
                ", L001_ST50_008='" + L001_ST50_008 + '\'' +
                ", L001_ST60_001=" + L001_ST60_001 +
                ", L001_ST60_002=" + L001_ST60_002 +
                ", L001_ST60_003='" + L001_ST60_003 + '\'' +
                ", L001_ST60_004=" + L001_ST60_004 +
                ", L001_ST60_005='" + L001_ST60_005 + '\'' +
                ", L001_ST70_001=" + L001_ST70_001 +
                ", L001_ST70_002='" + L001_ST70_002 + '\'' +
                ", L001_ST70_003='" + L001_ST70_003 + '\'' +
                ", L001_ST70_004=" + L001_ST70_004 +
                ", L001_ST70_005=" + L001_ST70_005 +
                ", L001_ST70_006=" + L001_ST70_006 +
                ", L001_ST70_007=" + L001_ST70_007 +
                ", L001_ST70_008=" + L001_ST70_008 +
                ", L001_ST70_009=" + L001_ST70_009 +
                ", L001_ST70_010=" + L001_ST70_010 +
                ", L001_ST70_011=" + L001_ST70_011 +
                ", L001_ST70_012=" + L001_ST70_012 +
                ", L001_ST70_013=" + L001_ST70_013 +
                ", L001_ST70_014=" + L001_ST70_014 +
                ", L001_ST70_015=" + L001_ST70_015 +
                ", L001_ST70_016=" + L001_ST70_016 +
                ", L001_ST70_017=" + L001_ST70_017 +
                ", L001_ST70_018=" + L001_ST70_018 +
                ", L001_ST70_019=" + L001_ST70_019 +
                ", L001_ST70_020=" + L001_ST70_020 +
                ", L001_ST70_021=" + L001_ST70_021 +
                ", L001_ST70_022=" + L001_ST70_022 +
                ", L001_ST70_023=" + L001_ST70_023 +
                ", L001_ST70_024=" + L001_ST70_024 +
                ", L001_ST70_025=" + L001_ST70_025 +
                ", L001_ST70_026=" + L001_ST70_026 +
                ", L001_ST70_027=" + L001_ST70_027 +
                ", L001_ST70_028='" + L001_ST70_028 + '\'' +
                ", L001_ST70_029=" + L001_ST70_029 +
                ", L001_ST70_030='" + L001_ST70_030 + '\'' +
                ", L001_ST80L_001=" + L001_ST80L_001 +
                ", L001_ST80L_002=" + L001_ST80L_002 +
                ", L001_ST80L_003=" + L001_ST80L_003 +
                ", L001_ST80L_004=" + L001_ST80L_004 +
                ", L001_ST80L_005='" + L001_ST80L_005 + '\'' +
                ", L001_ST80L_006=" + L001_ST80L_006 +
                ", L001_ST80L_007='" + L001_ST80L_007 + '\'' +
                ", L001_ST80R_001=" + L001_ST80R_001 +
                ", L001_ST80R_002=" + L001_ST80R_002 +
                ", L001_ST80R_003=" + L001_ST80R_003 +
                ", L001_ST80R_004='" + L001_ST80R_004 + '\'' +
                ", L001_ST80R_005='" + L001_ST80R_005 + '\'' +
                ", L001_ST80R_006=" + L001_ST80R_006 +
                ", L001_ST80R_007=" + L001_ST80R_007 +
                ", L001_ST80R_008=" + L001_ST80R_008 +
                ", L001_ST80R_009=" + L001_ST80R_009 +
                ", L001_ST80R_010='" + L001_ST80R_010 + '\'' +
                ", L001_ST80R_011=" + L001_ST80R_011 +
                ", L001_ST80R_012=" + L001_ST80R_012 +
                ", L001_ST80R_013=" + L001_ST80R_013 +
                ", L001_ST80R_014=" + L001_ST80R_014 +
                ", L001_ST80R_015=" + L001_ST80R_015 +
                ", L001_ST80R_016='" + L001_ST80R_016 + '\'' +
                ", L001_ST80R_017=" + L001_ST80R_017 +
                ", L001_ST80R_018='" + L001_ST80R_018 + '\'' +
                '}';
    }

    public String getPRO_Model() {
        return PRO_MODEL;
    }

    public void setPRO_Model(String PRO_Model) {
        this.PRO_MODEL = PRO_MODEL;
    }

    public MesClass4(long l001_ID, String PRO_CODE, String PRO_MODEL, Integer l001_ST00_001, Float l001_ST00_002, Float l001_ST00_003, Float l001_ST00_004, String l001_ST00_005, Integer l001_ST00_006, String l001_ST00_007, Integer l001_ST10R_001, String l001_ST10R_002, String l001_ST10R_003, Float l001_ST10R_004, Float l001_ST10R_005, Float l001_ST10R_006, Float l001_ST10R_007, Integer l001_ST10R_008, Float l001_ST10R_009, Float l001_ST10R_010, Float l001_ST10R_011, Float l001_ST10R_012, Float l001_ST10R_013, Float l001_ST10R_014, String l001_ST10R_015, Integer l001_ST10R_016, String l001_ST10R_017, Integer l001_ST20L_001, Float l001_ST20L_002, Float l001_ST20L_003, Float l001_ST20L_004, Float l001_ST20L_005, Float l001_ST20L_006, String l001_ST20L_007, Integer l001_ST20L_008, String l001_ST20L_009, Integer l001_ST20R_001, Float l001_ST20R_002, Float l001_ST20R_003, Integer l001_ST20R_004, Float l001_ST20R_005, String l001_ST20R_006, Integer l001_ST20R_007, String l001_ST20R_008, Integer l001_ST30_001, Float l001_ST30_002, Float l001_ST30_003, Float l001_ST30_004, Float l001_ST30_005, Float l001_ST30_006, String l001_ST30_007, Integer l001_ST30_008, String l001_ST30_009, Float l001_ST40L_001, Float l001_ST40L_002, Integer l001_ST40L_003, Float l001_ST40L_004, String l001_ST40L_005, Integer l001_ST40L_006, String l001_ST40L_007, Float l001_ST40R_001, Float l001_ST40R_002, Integer l001_ST40R_003, Float l001_ST40R_004, Float l001_ST40R_005, String l001_ST40R_006, Integer l001_ST40R_007, String l001_ST40R_008, Integer l001_ST50_001, Float l001_ST50_002, Float l001_ST50_003, Float l001_ST50_004, Float l001_ST50_005, String l001_ST50_006, Integer l001_ST50_007, String l001_ST50_008, Integer l001_ST60_001, Float l001_ST60_002, String l001_ST60_003, Integer l001_ST60_004, String l001_ST60_005, Integer l001_ST70_001, String l001_ST70_002, String l001_ST70_003, Float l001_ST70_004, Float l001_ST70_005, Float l001_ST70_006, Float l001_ST70_007, Float l001_ST70_008, Float l001_ST70_009, Integer l001_ST70_010, Float l001_ST70_011, Float l001_ST70_012, Float l001_ST70_013, Float l001_ST70_014, Float l001_ST70_015, Float l001_ST70_016, Float l001_ST70_017, Float l001_ST70_018, Float l001_ST70_019, Float l001_ST70_020, Float l001_ST70_021, Float l001_ST70_022, Float l001_ST70_023, Float l001_ST70_024, Float l001_ST70_025, Float l001_ST70_026, Float l001_ST70_027, String l001_ST70_028, Integer l001_ST70_029, String l001_ST70_030, Integer l001_ST80L_001, Float l001_ST80L_002, Float l001_ST80L_003, Float l001_ST80L_004, String l001_ST80L_005, Integer l001_ST80L_006, String l001_ST80L_007, Integer l001_ST80R_001, Integer l001_ST80R_002, Float l001_ST80R_003, String l001_ST80R_004, String l001_ST80R_005, Float l001_ST80R_006, Integer l001_ST80R_007, Float l001_ST80R_008, Float l001_ST80R_009, String l001_ST80R_010, Float l001_ST80R_011, Float l001_ST80R_012, Float l001_ST80R_013, Integer l001_ST80R_014, Float l001_ST80R_015, String l001_ST80R_016, Integer l001_ST80R_017, String l001_ST80R_018) {
        L001_ID = l001_ID;
        this.PRO_CODE = PRO_CODE;
        this.PRO_MODEL = PRO_MODEL;
        L001_ST00_001 = l001_ST00_001;
        L001_ST00_002 = l001_ST00_002;
        L001_ST00_003 = l001_ST00_003;
        L001_ST00_004 = l001_ST00_004;
        L001_ST00_005 = l001_ST00_005;
        L001_ST00_006 = l001_ST00_006;
        L001_ST00_007 = l001_ST00_007;
        L001_ST10R_001 = l001_ST10R_001;
        L001_ST10R_002 = l001_ST10R_002;
        L001_ST10R_003 = l001_ST10R_003;
        L001_ST10R_004 = l001_ST10R_004;
        L001_ST10R_005 = l001_ST10R_005;
        L001_ST10R_006 = l001_ST10R_006;
        L001_ST10R_007 = l001_ST10R_007;
        L001_ST10R_008 = l001_ST10R_008;
        L001_ST10R_009 = l001_ST10R_009;
        L001_ST10R_010 = l001_ST10R_010;
        L001_ST10R_011 = l001_ST10R_011;
        L001_ST10R_012 = l001_ST10R_012;
        L001_ST10R_013 = l001_ST10R_013;
        L001_ST10R_014 = l001_ST10R_014;
        L001_ST10R_015 = l001_ST10R_015;
        L001_ST10R_016 = l001_ST10R_016;
        L001_ST10R_017 = l001_ST10R_017;
        L001_ST20L_001 = l001_ST20L_001;
        L001_ST20L_002 = l001_ST20L_002;
        L001_ST20L_003 = l001_ST20L_003;
        L001_ST20L_004 = l001_ST20L_004;
        L001_ST20L_005 = l001_ST20L_005;
        L001_ST20L_006 = l001_ST20L_006;
        L001_ST20L_007 = l001_ST20L_007;
        L001_ST20L_008 = l001_ST20L_008;
        L001_ST20L_009 = l001_ST20L_009;
        L001_ST20R_001 = l001_ST20R_001;
        L001_ST20R_002 = l001_ST20R_002;
        L001_ST20R_003 = l001_ST20R_003;
        L001_ST20R_004 = l001_ST20R_004;
        L001_ST20R_005 = l001_ST20R_005;
        L001_ST20R_006 = l001_ST20R_006;
        L001_ST20R_007 = l001_ST20R_007;
        L001_ST20R_008 = l001_ST20R_008;
        L001_ST30_001 = l001_ST30_001;
        L001_ST30_002 = l001_ST30_002;
        L001_ST30_003 = l001_ST30_003;
        L001_ST30_004 = l001_ST30_004;
        L001_ST30_005 = l001_ST30_005;
        L001_ST30_006 = l001_ST30_006;
        L001_ST30_007 = l001_ST30_007;
        L001_ST30_008 = l001_ST30_008;
        L001_ST30_009 = l001_ST30_009;
        L001_ST40L_001 = l001_ST40L_001;
        L001_ST40L_002 = l001_ST40L_002;
        L001_ST40L_003 = l001_ST40L_003;
        L001_ST40L_004 = l001_ST40L_004;
        L001_ST40L_005 = l001_ST40L_005;
        L001_ST40L_006 = l001_ST40L_006;
        L001_ST40L_007 = l001_ST40L_007;
        L001_ST40R_001 = l001_ST40R_001;
        L001_ST40R_002 = l001_ST40R_002;
        L001_ST40R_003 = l001_ST40R_003;
        L001_ST40R_004 = l001_ST40R_004;
        L001_ST40R_005 = l001_ST40R_005;
        L001_ST40R_006 = l001_ST40R_006;
        L001_ST40R_007 = l001_ST40R_007;
        L001_ST40R_008 = l001_ST40R_008;
        L001_ST50_001 = l001_ST50_001;
        L001_ST50_002 = l001_ST50_002;
        L001_ST50_003 = l001_ST50_003;
        L001_ST50_004 = l001_ST50_004;
        L001_ST50_005 = l001_ST50_005;
        L001_ST50_006 = l001_ST50_006;
        L001_ST50_007 = l001_ST50_007;
        L001_ST50_008 = l001_ST50_008;
        L001_ST60_001 = l001_ST60_001;
        L001_ST60_002 = l001_ST60_002;
        L001_ST60_003 = l001_ST60_003;
        L001_ST60_004 = l001_ST60_004;
        L001_ST60_005 = l001_ST60_005;
        L001_ST70_001 = l001_ST70_001;
        L001_ST70_002 = l001_ST70_002;
        L001_ST70_003 = l001_ST70_003;
        L001_ST70_004 = l001_ST70_004;
        L001_ST70_005 = l001_ST70_005;
        L001_ST70_006 = l001_ST70_006;
        L001_ST70_007 = l001_ST70_007;
        L001_ST70_008 = l001_ST70_008;
        L001_ST70_009 = l001_ST70_009;
        L001_ST70_010 = l001_ST70_010;
        L001_ST70_011 = l001_ST70_011;
        L001_ST70_012 = l001_ST70_012;
        L001_ST70_013 = l001_ST70_013;
        L001_ST70_014 = l001_ST70_014;
        L001_ST70_015 = l001_ST70_015;
        L001_ST70_016 = l001_ST70_016;
        L001_ST70_017 = l001_ST70_017;
        L001_ST70_018 = l001_ST70_018;
        L001_ST70_019 = l001_ST70_019;
        L001_ST70_020 = l001_ST70_020;
        L001_ST70_021 = l001_ST70_021;
        L001_ST70_022 = l001_ST70_022;
        L001_ST70_023 = l001_ST70_023;
        L001_ST70_024 = l001_ST70_024;
        L001_ST70_025 = l001_ST70_025;
        L001_ST70_026 = l001_ST70_026;
        L001_ST70_027 = l001_ST70_027;
        L001_ST70_028 = l001_ST70_028;
        L001_ST70_029 = l001_ST70_029;
        L001_ST70_030 = l001_ST70_030;
        L001_ST80L_001 = l001_ST80L_001;
        L001_ST80L_002 = l001_ST80L_002;
        L001_ST80L_003 = l001_ST80L_003;
        L001_ST80L_004 = l001_ST80L_004;
        L001_ST80L_005 = l001_ST80L_005;
        L001_ST80L_006 = l001_ST80L_006;
        L001_ST80L_007 = l001_ST80L_007;
        L001_ST80R_001 = l001_ST80R_001;
        L001_ST80R_002 = l001_ST80R_002;
        L001_ST80R_003 = l001_ST80R_003;
        L001_ST80R_004 = l001_ST80R_004;
        L001_ST80R_005 = l001_ST80R_005;
        L001_ST80R_006 = l001_ST80R_006;
        L001_ST80R_007 = l001_ST80R_007;
        L001_ST80R_008 = l001_ST80R_008;
        L001_ST80R_009 = l001_ST80R_009;
        L001_ST80R_010 = l001_ST80R_010;
        L001_ST80R_011 = l001_ST80R_011;
        L001_ST80R_012 = l001_ST80R_012;
        L001_ST80R_013 = l001_ST80R_013;
        L001_ST80R_014 = l001_ST80R_014;
        L001_ST80R_015 = l001_ST80R_015;
        L001_ST80R_016 = l001_ST80R_016;
        L001_ST80R_017 = l001_ST80R_017;
        L001_ST80R_018 = l001_ST80R_018;
    }

    public MesClass4() {
    }
}