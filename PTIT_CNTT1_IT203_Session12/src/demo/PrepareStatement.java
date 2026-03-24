package demo;

import java.sql.*;

class PrepareStatementDemo {
    // Kết thừa statement
    // Cho phép truyền tham số vào sql thông qua setter
//    static void main(String[] args) throws SQLException, ClassNotFoundException {
//        try(Connection conn = ConnectDB.getConnection();
//            PreparedStatement pre = conn.prepareStatement("SELECT * FROM student where id = ?"))
//        {
//            // truyền tham số nếu có
//            pre.setInt(1,2);
//            // thực thi câu lệnh
//            ResultSet rs = pre.executeQuery();
//            if(rs.next()){
//                // lấy thông qua get
//                System.out.println(rs.getString(1));
//            }
//        }catch(Exception e){
//            System.out.println(e.getMessage());
//        }
//    }

    static void main(String[] args) throws SQLException, ClassNotFoundException {
//        try(Connection conn = ConnectDB.getConnection();
//            PreparedStatement pre = conn.prepareStatement("INSERT INTO Student(id,name) VALUES(?,?)"))
//        {
//            // truyền tham số nếu có
//            pre.setInt(1,5);
//            pre.setString(2,"Sơn");
//            // thực thi câu lệnh
//            int rs = pre.executeUpdate();
//            if(rs == 1){
//                System.out.println("Thêm thành công!");
//            }
//        }catch(Exception e){
//            System.out.println(e.getMessage());
//        }

        try(Connection conn = ConnectDB.getConnection();
            PreparedStatement pre = conn.prepareStatement("UPDATE Student SET name = ? WHERE id = ?"))
        {
            // truyền tham số nếu có
            pre.setString(1,"Sơn Đào");
            pre.setInt(2,5);
            // thực thi câu lệnh
            int rs = pre.executeUpdate();
            if(rs == 1){
                System.out.println("Cập nhật thành công!");
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
