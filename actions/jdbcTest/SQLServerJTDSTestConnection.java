package jdbcTest;

import java.sql.*;

public class SQLServerJTDSTestConnection {
    public static Connection getMyConnection() throws SQLException, ClassNotFoundException {
        return SQLServerJTDSConnUtils.getSQLServerConnection();
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        System.out.println("Get Connection....");

        // Lấy ra đối tượng Connection kết nối vào database
        Connection conn = SQLServerJTDSTestConnection.getMyConnection();
        System.out.println("Opened connection: " + conn);

        // Tạo ra 1 đối tượng cho Statement
        Statement statement = conn.createStatement();
        String sql = "select * from dbo.BRANCH";
        String insertSql = "insert into dbo.BRANCH (ADDRESS, CITY, NAME, STATE, ZIP_CODE) values ('123 Tran Quoc Toan', 'Ho Chi Minh', 'Software Testing', 'HCM','123456');";
        String paramSql = "select EMP_ID, FIRST_NAME, TITLE, DEPT_ID from EMPLOYEE where TITLE like ? and DEPT_ID = ?";

//        int rowCount = statement.executeUpdate(insertSql);
//        System.out.println("Row count affect = " + rowCount);

        PreparedStatement pstm = conn.prepareStatement(paramSql);
        pstm.setString(1,"%Pre%");
        pstm.setInt(2,3);

        // Thực thi câu lệnh SQL trả về đối tượng ResultSet
//        ResultSet rs = statement.executeQuery(sql);
        ResultSet rs = pstm.executeQuery();

        // Duyệt trên kết quả trả về
        while (rs.next()){
            // Di chuyển con trỏ xuống bản ghi kế tiếp
            System.out.println("------------------------");
            System.out.println(rs.getInt(1));
            System.out.println(rs.getString(2));
            System.out.println(rs.getString(3));
            System.out.println(rs.getInt(4));
//            System.out.println("Emp BRANCH_ID: " + rs.getInt("BRANCH_ID"));
//            System.out.println("Emp ADDRESS: " + rs.getString("ADDRESS"));
//            System.out.println("Emp CITY: " + rs.getString("CITY"));
//            System.out.println("Emp NAME: " + rs.getString("NAME"));
//            System.out.println("Emp STATE: " + rs.getString("STATE"));
//            System.out.println("Emp ZIP_CODE: " + rs.getString("ZIP_CODE"));
        }
        // Đóng kết nối
        conn.close();
        System.out.println("-----------------Close Connection-----------------");
    }
}
