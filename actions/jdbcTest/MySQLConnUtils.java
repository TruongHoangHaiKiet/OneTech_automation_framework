package jdbcTest;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;

public class MySQLConnUtils {
    public static Connection getMySQLConnection(){
        String hostname = "localhost";
        String dbName = "kiet_automation_test";
        String userName = "root";
        String passWord = "";
        return getMySQLConnection(hostname,dbName,userName,passWord);
    }

    private static Connection getMySQLConnection(String hostName, String dbName, String userName, String passWord){
        Connection conn = null;
        try {
            // Khai báo class Driver cho MySQL
            // Việc này cần thiết với Java 5
            // Java 6 tự động tìm kiếm Driver thích hợp - Không bắt buộc cần dòng này
//            Class.forName("com.mysql.jdbc.Driver");

            // Cấu trúc URL Connection dành cho MySQL
            // Ví dụ: jdbc:mysql://localhost:3306/automation
            String connectionURL = "jdbc:mysql://" + hostName + ":3306/" + dbName;
            conn = DriverManager.getConnection(connectionURL,userName, passWord);
        }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}
