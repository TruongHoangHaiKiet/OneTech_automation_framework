package jdbcTest;

import java.sql.Connection;
import java.sql.DriverManager;

public class SQLServerJTDSConnUtils {
    public static Connection getSQLServerConnection(){
        String hostName = "localhost";
        String sqlInstanceName = "SQLEXPRESS";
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
            String connectionURL = "jdbc:jtds:sqlserver://" + hostName + ":1433/" + dataBase + ";instance=" + sqlInstanceName;
            conn = DriverManager.getConnection(connectionURL,useName,passWord);

        }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}
