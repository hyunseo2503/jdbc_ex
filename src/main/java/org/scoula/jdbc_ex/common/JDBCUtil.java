package org.scoula.jdbc_ex.common;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCUtil {

    // 1~2 단계 전용 응집도 높은 클래스

    // [2단계 보관함] connection 연결통로를 담을 상자 : 공용 conn
    static Connection conn = null;
    // 클래스 초기화 블록, JDBCUtil 소속 메서드 호출시 무조건 1회 자동 실행
    static{
            Properties properties = new Properties();
        try {
            properties.load(JDBCUtil.class.getResourceAsStream("/application.properties"));
            String driver = properties.getProperty("driver");
            String url = properties.getProperty("url");
            String id = properties.getProperty("id");
            String password = properties.getProperty("password");

            // 1. Driver 클래스(MySQL 전문) 로딩 및 등록
            Class.forName(driver);

            // 2. DB 연결(Connection 연결통로 생성)
            conn = DriverManager.getConnection(url, id, password);

        } catch (IOException | SQLException | ClassNotFoundException e) {
//            throw new RuntimeException(e);
            System.out.println("예외처리됨.");
        }
    }


    public static Connection getConnection(){
        // static메서드 안에서 사용하는 필드 또한 static이어야 함.
        return conn;
    }

    public static void close(){
        if(conn != null){
            try {
                conn.close();
            } catch (SQLException e) {
                System.out.println("예외처리 완료");
            }
            conn = null;
        }
    }

}
