package org.example.utils;

import java.sql.*;

public class DBConnectionUtil {
    public static Connection getConnection(){
        Connection con = null;
        try {
            //Nạp lớp thư viện
            Class.forName("org.postgresql.Driver");
            //Mở kết nối
            con = DriverManager.getConnection("jdbc:postgresql://aws-1-ap-southeast-1.pooler.supabase.com:5432/rikkeiphone-shop","postgres.mnyptwdfcenzdeioinlq","M0b-2Z2l-v1R");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }
    public static void closeAll(Connection con, Statement ps, ResultSet rs){
        if(rs!=null){
            try {
                rs.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(ps!=null){
            try {
                ps.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(con!=null){
            try {
                con.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
