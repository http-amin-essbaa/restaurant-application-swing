package modules;
import db.*;
import java.sql.*;

public class Plates {

    static Conn conn = new Conn();
    
    // for get all plats from db 
    public static ResultSet getAllPlates() {
        try {
            conn.connect();
            Statement stm = conn.getConnection().createStatement();
            String sql1 = "SELECT * FROM plats;";
            ResultSet res = stm.executeQuery(sql1);
            return res;
        } catch (SQLException e) {
            e.printStackTrace();
        }
         
        return null;
    }
    // for add plats to plats table
    public static int  addPlate(String name,String description,float price) {
        try {
            conn.connect();
            PreparedStatement stm = conn.getConnection().prepareStatement("INSERT INTO plats (name,description,price) VALUES (?,?,?);", Statement.RETURN_GENERATED_KEYS);
            stm.setString(1, name);
            stm.setString(2, description);
            stm.setFloat(3, price);
            stm.executeUpdate();
            ResultSet rs = stm.getGeneratedKeys();
            if (rs.next()) {
                // Retrieve the generated ID
                int generatedId = rs.getInt(1);
               return generatedId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    // remove plate from plats table
    public  static void deletePlate(int platid) {
        try {
            conn.connect();
            PreparedStatement stm = conn.getConnection().prepareStatement("DELETE FROM plats WHERE platid=?;");
            stm.setInt(1, platid);
            stm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // update plate from plats table
    public static void  editPlate(int platid,String name,String description,float price) {
        try {
            conn.connect();
            PreparedStatement stm = conn.getConnection().prepareStatement("UPDATE  plats SET name=?,description=?,price=? WHERE platid=?;");
            stm.setString(1, name);
            stm.setString(2, description);
            stm.setFloat(3, price);
            stm.setInt(4, platid);
            stm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void PlatesDisconnect() {
        try {
            conn.disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
