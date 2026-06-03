package org.scoula.jdbc_ex;

import org.junit.jupiter.api.*;
import org.scoula.jdbc_ex.common.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CrudTest {
    Connection con = JDBCUtil.getConnection();

    @AfterAll
    static void close(){
        JDBCUtil.close();
    }

    @Test
    @Order(1)
    @DisplayName("새로운 user 등록, 회원가입 테스트")
    public void insertUser() throws SQLException {
        String sql = "insert into users(id, password, name, role) values(?,?,?,?)";
        PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setString(1, "winne");
        pstmt.setString(2, "1234");
        pstmt.setString(3, "winnnn");
        pstmt.setString(4, "admin");

        int count = pstmt.executeUpdate();
        Assertions.assertEquals(1, count);
    }

}
