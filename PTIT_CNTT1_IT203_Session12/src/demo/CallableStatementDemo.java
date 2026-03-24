package demo;

import java.sql.*;

public class CallableStatementDemo {
    static void main(String[] args) throws SQLException, ClassNotFoundException {
//        try(
//                Connection conn = ConnectDB.getConnection();
//                CallableStatement call = conn.prepareCall("{call deleteStudentById(?)}");
//        ){
//            call.setInt(1,1);
//
//            int rs = call.executeUpdate();
//            if(rs>0){
//                System.out.println("Xoá thành công!");
//            }
//        }catch(Exception e){
//            System.out.println(e.getMessage());
//        }

//        try(
//                Connection conn = ConnectDB.getConnection();
//                CallableStatement call = conn.prepareCall("{call countStudent(?)}");
//        ){
//            // đăng ký tham số out nếu có
//            call.registerOutParameter(1,Types.INTEGER);
//            // thực thi
//            call.execute();
//            // lấy tham số out và sử dụng
//            int countOut = call.getInt(1);
//            System.out.println("count : " + countOut);
//        }catch(Exception e){
//            System.out.println(e.getMessage());
//        }

        try(
                Connection conn = ConnectDB.getConnection();
                CallableStatement call = conn.prepareCall("{call getStudents(?)}");
        ){
            // đăng ký tham số out nếu có
            call.registerOutParameter(1,Types.INTEGER);
            // thực thi
            call.execute();
            // lấy tham số out và sử dụng
            int countOut = call.getInt(1);
            ResultSet resultSet = call.getResultSet();
            while(resultSet.next()){
                System.out.println("\nID : "+resultSet.getInt(1) + "\nName : "+resultSet.getString(2));
            }
            System.out.println("count : " + countOut);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
