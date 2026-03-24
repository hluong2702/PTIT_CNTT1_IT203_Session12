package BTVN.BTTHTH.Dao;

import BTVN.BTTHTH.config.DatabaseConnection;

import java.sql.*;

public class MedicineDao {
    public void updateMedicineStock(int id, int addedQuantity){
        try(Connection conn = DatabaseConnection.getConnection()){
            try (PreparedStatement pstmt = conn.prepareStatement("UPDATE medicines SET stock = stock + ? WHERE id = ?")){
                pstmt.setInt(1, addedQuantity);
                pstmt.setInt(2, id);
                if(pstmt.executeUpdate() == 1){
                    System.out.println("Cập nhật thành công!");
                }else{
                    System.out.println("Cập nhật thất bại!");
                }
            }
        }catch(Exception e){
            System.out.println("Error : "+e.getMessage());
        }
    }

    public void findMedicinesByPriceRange(double minPrice, double maxPrice){
        try(Connection conn = DatabaseConnection.getConnection()){
            try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM medicines WHERE price BETWEEN ? AND ?")){
                pstmt.setDouble(1, minPrice);
                pstmt.setDouble(2, maxPrice);
                ResultSet rs = pstmt.executeQuery();
                if(!rs.next()){
                    System.out.println("Không có thuốc nào phù hợp!");
                    return;
                }
                while(rs.next()){
                    System.out.println("\nID : "+rs.getInt("id") + "\nName : " +rs.getString("name") + "\nPrice : "+rs.getDouble("price") + "\nStock : " + rs.getInt("stock"));
                }
            }
        }catch(Exception e){
            System.out.println("Error : "+e.getMessage());
        }
    }

    public void CalculatePrescriptionTotal(int id){
        String sql = "{call CalculatePrescriptionTotal(?, ?)}";

        try(Connection conn = DatabaseConnection.getConnection()){
            try (CallableStatement pstmt = conn.prepareCall(sql)){
                pstmt.setInt(1, id);
                pstmt.registerOutParameter(2, Types.DECIMAL);
                pstmt.execute();

                double prescriptionTotal = pstmt.getDouble(2);
                if(prescriptionTotal > 0){
                    System.out.println("Prescription total : " + prescriptionTotal);
                }else{
                    System.out.println("Không tìm thấy đơn thuốc hợp lệ!");
                }
            }

        }catch(Exception e){
            System.out.println("Error : "+e.getMessage());
        }
    }

    public void showDailyRevenue(String date){
        String sql = "{call GetDailyRevenue(?, ?)}";
        try(Connection conn = DatabaseConnection.getConnection()){
            try (CallableStatement pstmt = conn.prepareCall(sql)){
                Date sqlDate = Date.valueOf(date);
                pstmt.setDate(1, sqlDate);
                pstmt.registerOutParameter(2, Types.DECIMAL);
                pstmt.execute();

                double revenue = pstmt.getDouble(2);
                System.out.printf("Tổng doanh thu ngày %s là: %,.2f VNĐ\n", date, revenue);
            }
        }catch(Exception e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
