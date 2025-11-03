package controllers;
import java.sql.*;

import modules.Orders;

public class OrdersControllers {
    public static String[][] getAllOrders() {
         int size =0 ; 
         try {
            ResultSet res1 = Orders.getAllOrders();
            while (res1.next()) {
                size++;
            }
            String[][] rows = new String[size][6];
            int i = 0;
            ResultSet res2 = Orders.getAllOrders();
            while (res2.next()) {
                rows[i][0] = res2.getInt("ordid")+"";
                rows[i][1] = res2.getString("plate");
                rows[i][2] = res2.getString("client");
                rows[i][3] = res2.getString("address");
                rows[i][4] = res2.getFloat("price")+" $";
                rows[i][5] = res2.getString("state");
                i++;
            }
            return rows;
         } catch (SQLException e) {
            e.printStackTrace();
         }
         return null;
    }

    public static void changeOrderState(int ordid,String State) {
            Orders.changeOrderState(ordid, State);
    }

    public static String[] addOrderByClient(String uid,String platid,String address) {
        int uidint = Integer.parseInt(uid);
        int id = Integer.parseInt(platid);
        ResultSet res = Orders.addOrderByClient(uidint, id,address);
        String[] row = new String[5];
        try {
            while (res.next()) {
              row[0] = res.getInt("ordid")+"";
              row[1] = res.getString("plate");
              row[2] = res.getString("address");
              row[3] = res.getFloat("price")+"$";
              row[4] = res.getString("state");
            }
            return row;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static String[][] getOrdersByClient(String uid) {
        int uidint = Integer.parseInt(uid);
        try {
            int size = 0;
            ResultSet res1 = Orders.getOrdersByUser(uidint);
            while (res1.next()) {
                size++;
            } 
            String[][] rows = new String[size][5];
            ResultSet res2 = Orders.getOrdersByUser(uidint);
            int i = 0;
            while (res2.next()) {
                rows[i][0] = res2.getInt("ordid")+"";
                rows[i][1] = res2.getString("plate");
                rows[i][2] = res2.getString("address");
                rows[i][3] = res2.getFloat("price")+" $";
                rows[i][4] = res2.getString("state");
                i++;
            }
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
}
