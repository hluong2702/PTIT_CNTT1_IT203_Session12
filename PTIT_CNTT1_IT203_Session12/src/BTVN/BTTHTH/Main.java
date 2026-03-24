package BTVN.BTTHTH;

import BTVN.BTTHTH.Dao.MedicineDao;
import BTVN.BTTHTH.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws SQLException {
        MedicineDao medicineDao = new MedicineDao();
        Connection conn = null;
        Statement stmt = null;
        try{
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
        }catch(Exception e){
            System.out.println("Lỗi kết nối DB");
        }
        Main.initDB(stmt);
        Main.insertSampleData(stmt);

        medicineDao.updateMedicineStock(1,15);
        medicineDao.findMedicinesByPriceRange(4000,15000);
        medicineDao.CalculatePrescriptionTotal(2);
        medicineDao.showDailyRevenue("2026-03-23");
    }

    static void initDB(Statement stmt){
        String createTable1 = "CREATE TABLE IF NOT EXISTS medicines ("
                + "id INT PRIMARY KEY AUTO_INCREMENT, "
                + "name VARCHAR(255), "
                + "price FLOAT, "
                + "stock INT"
                + ");";

        String createTable2 = "CREATE TABLE IF NOT EXISTS prescriptions ("
                + "id INT PRIMARY KEY AUTO_INCREMENT, "
                + "medicine_id INT, "
                + "FOREIGN KEY(medicine_id) REFERENCES medicines(id) ON DELETE CASCADE, "
                + "quantity_sold INT, "
                + "sale_date DATETIME DEFAULT CURRENT_TIMESTAMP "
                + ");";

        String dropProcedure = "DROP PROCEDURE IF EXISTS CalculatePrescriptionTotal";

        String createProcedure = "CREATE PROCEDURE CalculatePrescriptionTotal("
                + "IN p_id INT, OUT p_total DECIMAL(18,2)) "
                + "BEGIN "
                + "    SELECT (pre.quantity_sold * med.price) INTO p_total "
                + "    FROM prescriptions pre "
                + "    JOIN medicines med ON pre.medicine_id = med.id "
                + "    WHERE pre.id = p_id; "
                + "END";
        try{
            stmt.execute(createTable1);
            stmt.execute(createTable2);
            stmt.execute(dropProcedure);
            stmt.execute(createProcedure);
        }catch(Exception e){
            System.out.println("Errror : "+e.getMessage());
        }
    }

    static void insertSampleData(Statement stmt) throws SQLException {
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM medicines");
        rs.next();
        if (rs.getInt(1) > 0) return;
        try{
            stmt.execute("INSERT INTO medicines (name, price, stock) VALUES ('Paracetamol', 5000, 100)");
            stmt.execute("INSERT INTO medicines (name, price, stock) VALUES ('Panadol Extra', 12000, 50)");
            stmt.execute("INSERT INTO medicines (name, price, stock) VALUES ('Vitamin C', 2000, 200)");
            stmt.execute("INSERT INTO prescriptions (medicine_id, quantity_sold, sale_date) VALUES (1, 5, NOW())");
            stmt.execute("INSERT INTO prescriptions (medicine_id, quantity_sold, sale_date) VALUES (2, 2, NOW())");
            stmt.execute("INSERT INTO prescriptions (medicine_id, quantity_sold, sale_date) VALUES (3, 10, '2026-03-22 10:00:00')");
        }catch(Exception e){
            System.out.println("Errror : "+e.getMessage());
        }

    }
}
