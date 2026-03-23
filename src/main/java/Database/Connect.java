package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    public Connection conn = null;

    // ✅ Giữ đúng tên hàm cũ để DAO khỏi phải sửa
    public Connection connectSQL() throws SQLException {
        String user = "root";      // MySQL user
        String pass = "190505";          // password MySQL (nếu có thì điền)
        String url  = "jdbc:mysql://localhost:3306/qlcuoiky"
                + "?useSSL=false&serverTimezone=UTC";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pass);
            return conn;
        } catch (ClassNotFoundException e) {
            throw new SQLException("Thiếu MySQL Driver (mysql-connector-j).", e);
        }
    }
}
