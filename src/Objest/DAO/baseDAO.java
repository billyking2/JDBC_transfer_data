package Objest.DAO;


import util.JDBCUtil;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class baseDAO {

    public int executeUpdate(String sql,Object... params) throws SQLException {
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        if(params != null && params.length > 0){
            for (int i=0;i<params.length;i++){
                preparedStatement.setObject(i+1,params[i]);
            }
        }
        int row = preparedStatement.executeUpdate();
        preparedStatement.close();
        if(connection.getAutoCommit()) {
            JDBCUtil.release();
        }
        return row;
    }

    public <T> List<T> executeQuery(Class<T> clazz,String sql,Object... params) throws Exception {
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        if(params != null && params.length >0 ){
            for (int i=0;i<params.length;i++){
                preparedStatement.setObject(i+1,params[i]);
            }
        }
        ResultSet resultSet = preparedStatement.executeQuery();
        List<T> list = new ArrayList<>();
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();
        while (resultSet.next()){
            T t = clazz.newInstance();
            for (int i =1 ; i <= columnCount; i++) {
                Object value = resultSet.getObject(i);

                String columnLable = metaData.getColumnName(i);

                Field declaredField = clazz.getDeclaredField(columnLable);
                declaredField.setAccessible(true);
                declaredField.set(t,value);
            }
            list.add(t);
        }
        resultSet.close();
        preparedStatement.close();
        if(connection.getAutoCommit()) {
            JDBCUtil.release();
        }
        return list;
    }

    public <T> T executeQueryBean(Class<T> clazz,String sql,Object... params) throws Exception{
        List<T> list = this.executeQuery(clazz, sql, params);
        if(list == null || list.size()==0){
            return null;
        }
        return list.get(0);
    }
}
