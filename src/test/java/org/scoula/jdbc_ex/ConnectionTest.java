package org.scoula.jdbc_ex;

import org.junit.jupiter.api.Test;
import org.scoula.jdbc_ex.common.JDBCUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

// TDD

class ConnectionTest {

    @Test
    public void testConnection() throws ClassNotFoundException, SQLException {
        // 1.JDBC 드라이버 세팅
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("1. JDBC 드라이버 세팅(로딩) 성공");

        //2. DB 연결
        // 필요한 데이터 : url(ip + port + db명), username, pw
        String url = "jdbc:mysql://127.0.0.1:3306/jdbc_ex"; // 라이브러리 규칙
        String id = "scoula";
        String password = "1234";

        Connection conn = DriverManager.getConnection(url, id, password);
        System.out.println("2. DB 연결 성공 : " + conn);

        // 자원 연결 해제 필수! (RAM에서 내리기)
        conn.close();
    }

    @Test
    public void testConnection2(){
        //static 메서드라서 JDBCUtil에서 바로 가져다 쓸 수 있음
        Connection con2 = JDBCUtil.getConnection(); //connection객체 대여
        JDBCUtil.close();
    }



}