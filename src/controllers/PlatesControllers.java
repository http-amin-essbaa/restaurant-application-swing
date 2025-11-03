package controllers;
import modules.Plates;
import java.sql.*;



public class PlatesControllers {

    public static String[][] getAllPlates() {
        int size=0;
       try {
        ResultSet res = Plates.getAllPlates();
        while (res.next()) {
            size++;
        }
        String[][] rows = new String[size][5];
        ResultSet res2 = Plates.getAllPlates();
        int i=0;
        while (res2.next()) {
            rows[i][0] = res2.getInt("platid")+"";
            rows[i][1] = res2.getString("name");
            rows[i][2] = res2.getString("description");
            rows[i][3] = res2.getFloat("price")+"$";
            i++;
        }
        return rows;
       } catch (SQLException e) {
        e.printStackTrace();
       }
       return null;
    }
       
    public static int addPlate (String plate,String description,String price) {
        float pricef = Float.parseFloat(price);
        return Plates.addPlate(plate,description,pricef);
    } 
    public static void editPlate (String platid,String plate,String description,String price) {
        int id = Integer.parseInt(platid);
        float pricef = Float.parseFloat(price);
        Plates.editPlate(id,plate,description,pricef);
    }
    public static void deletePlate (String plaid) {
        int id = Integer.parseInt(plaid);
        Plates.deletePlate(id);
    }
}
