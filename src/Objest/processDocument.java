package cn.restcloud.etl.rule.ext;

import org.bson.Document;
import cn.restcloud.etl.base.IETLBaseEvent;
import cn.restcloud.etl.base.IETLBaseProcessEngine;
import cn.restcloud.etl.log.service.ETLProcessDebugLogUtil;
import cn.restcloud.framework.core.util.PrintUtil;
import cn.restcloud.framework.core.util.DocumentUtil;
import java.util.*;

/**
 * 一行拆分为多行数据处理
 * 根据配置的字段进行拆分，适配更新后的配置
 */
public class ETL_T00005_2KH3L15CGES implements IETLBaseEvent {

    // 配置的要拆分的字段列表（包含元数据字段）
    private static final String[] SPLIT_FIELDS = {
            "L001_ID", "PRO_CODE", "PRO_MODEL","L001_ST00_001", "L001_ST00_002", "L001_ST00_003",
            "L001_ST00_004", "L001_ST00_005", "L001_ST00_006", "L001_ST00_007"
    };

    @Override
    public String execute(IETLBaseProcessEngine engine, Document modelNodeDoc, Document indoc, String fieldId, String params) throws Exception {
        try {
            // 获取上一节点数据
            List<Document> docs = engine.getData(indoc);
            PrintUtil.o("docs "+docs);
            if (docs == null || docs.isEmpty()) {
                ETLProcessDebugLogUtil.log(engine, "警告", "没有输入数据");
                return "1";
            }

            List<Document> outputData = new ArrayList<>();
            int totalProcessed = 0;

            for (Document doc : docs) {
                // 处理每个文档
                PrintUtil.o("THIS IS THE DATA GET " + doc);
                if(doc.containsKey("L001_ID")){
                    Object id = doc.get("L001_ID");
                }
                else if (doc.containsKey("PRO_CODE")){
                    Object code = doc.get("PRO_CODE");
                }
                else if (doc.containsKey("PRO_MODEL")){
                    Object model = doc.get("PRO_MODEL");
                }



                Object result = processDocument(doc,id,code,model);

                if (result instanceof List) {
                    List<?> resultList = (List<?>) result;
                    for (Object item : resultList) {
                        if (item instanceof Map) {
                            Document outputDoc = new Document((Map<String, Object>) item);
                            outputData.add(outputDoc);
                            totalProcessed++;
                        }
                    }
                }
            }

            // 将处理结果放入输出文档
            if (!outputData.isEmpty()) {
                indoc.put("data", outputData);
                String logMsg = "成功处理 " + docs.size() + " 个输入文档，生成 " + outputData.size() + " 条输出记录";
                ETLProcessDebugLogUtil.log(engine, "成功", logMsg);
                PrintUtil.o(logMsg);




                for (int i = 0; i < outputData.size(); i++) {
                    PrintUtil.o("输出记录 " + (i+1) + ": " + outputData.get(i).toJson());
                }
            } else {
                ETLProcessDebugLogUtil.log(engine, "警告", "处理完成但没有生成输出数据");
            }

            return "1";

        } catch (Exception e) {
            String errorMsg = "处理失败: " + e.getMessage();
            ETLProcessDebugLogUtil.log(engine, "错误", errorMsg);
            PrintUtil.o(errorMsg);
            e.printStackTrace();
            return "0";
        }
    }

    private Object processDocument(Object document,Object id, Object code, Object model) {
        try {
            if (!(document instanceof Map)) {
                PrintUtil.o("Document is not a Map: " + document.getClass());
                return Collections.emptyList();
            }

            Map<String, Object> sourceData = (Map<String, Object>) document;
            List<Map<String, Object>> transformedData = new ArrayList<>();

            // 安全获取元数据字段


            // 调试信息 - 检查字段值
            PrintUtil.o("sourceData key is : " + sourceData.keySet());


            // 只处理配置的拆分字段（排除元数据字段）
            for (String fieldName : SPLIT_FIELDS) {
                if (sourceData.containsKey(fieldName) && !isMetadataField(fieldName)) {
                    Object fieldValue = sourceData.get(fieldName);

                    // 创建转换后的记录
                    Map<String, Object> transformedRow = createTransformedRow(
                            id, qrCode, model, fieldName, fieldValue
                    );

                    if (transformedRow != null) {
                        transformedData.add(transformedRow);
                    }
                }
            }


            return transformedData;

        } catch (Exception e) {
            PrintUtil.o("Error transforming document: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private boolean isMetadataField(String fieldName) {
        return "L001_ID".equals(fieldName) ||
                "PRO_CODE".equals(fieldName) ||
                "PRO_MODEL".equals(fieldName);
    }

    private Object getFieldValueSafe(Map<String, Object> sourceData, String fieldName) {
        Object value = sourceData.get(fieldName);
        // 确保关键字段不为空
        if (value == null || value.toString().trim().isEmpty()) {
            return "null";
        }
        return value;
    }

    private Map<String, Object> createTransformedRow(Object id, Object qrCode, Object model,
                                                     String testName, Object testValue) {
        try {
            Map<String, Object> row = new LinkedHashMap<>();

            // 确保关键字段有值
            row.put("ID", null);
            row.put("QR_CODE", qrCode != null ? qrCode : "");
            row.put("MODEL", model != null ? model : "");
            row.put("TEST_NAME", testName);
            row.put("TEST_VALUE", safeToString(testValue));

            return row;

        } catch (Exception e) {
            PrintUtil.o("Error creating row for " + testName + ": " + e.getMessage());
            return null;
        }
    }

    private String safeToString(Object value) {
        if (value == null) {
            return "";
        }

        if (value instanceof ArrayList) {
            ArrayList<?> list = (ArrayList<?>) value;
            if (list.isEmpty()) {
                return "";
            }
            Object firstItem = list.get(0);
            return firstItem != null ? firstItem.toString() : "";
        }

        return value.toString();
    }
}