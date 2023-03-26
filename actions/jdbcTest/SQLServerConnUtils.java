package jdbcTest;

import java.sql.Connection;
import java.sql.DriverManager;

public class SQLServerConnUtils {
    public static Connection getSQLServerConnection(){
        String hostName = "localhost";
        String sqlInstanceName = "DESKTOP-SC0K1LD";
        String dataBase = "automationtest";
        String userName = "sa";
        String passWord = "123456";
        return getSQLServerConnection(hostName, sqlInstanceName, dataBase, userName, passWord);
    }
    public static Connection getSQLServerConnection(String hostName, String sqlInstanceName, String dataBase, String useName, String passWord){
        Connection conn = null;
        try{
            // Khai báo class Driver cho SQLServer
            // Việc này cần thiết cho java 5
            // Java 6 tự động tìm kiếm Driver thích hợp - không bắt buộc cần dòng này
            Class.forName("net.sourceforge.jtds.jdbc.Driver");

            // Cấu trúc URL Connection dành cho SQL Server
            // Ví dụ:
            // jdbc:jtds:sqlserver://localhost:1433/automationfc;instance=SQLEXPRESS
            String connectionURL = "jdbc:sqlserver://" + hostName + ":1433" + ";instance=" + sqlInstanceName + ";databaseName=" + dataBase;
            conn = DriverManager.getConnection(connectionURL,useName,passWord);

        }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}
