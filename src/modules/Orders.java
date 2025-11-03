package modules;

import java.sql.*;
import db.Conn;


public class Orders {
    static Conn conn=new Conn();
    static ResultSet res = null;
        public static ResultSet getAllOrders()  {
            try {
                conn.connect();
                Statement stm=conn.getConnection().createStatement();
                String sql="SELECT ordid,name as plate,username as client,address,price,state FROM orders,users,plats WHERE orders.uid = users.uid AND orders.platid = plats.platid AND state='In processing...';";
                res=stm.executeQuery(sql);
                return res;
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        public static ResultSet getOrdersByUser(int uid)  {
            try {
                conn.connect();
                PreparedStatement stm=conn.getConnection().prepareStatement(" SELECT ordid,name as plate,address,price,state FROM orders,plats WHERE orders.platid = plats.platid  AND orders.uid = ?;");              
                    stm.setInt(1,uid);
                    res=stm.executeQuery();
                    return res;
               
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        public static void  changeOrderState(int ordid,String state) {
             try {
                conn.connect();
                PreparedStatement stm = conn.getConnection().prepareStatement("UPDATE orders SET state=? WHERE ordid=?;");
                stm.setString(1, state);
                stm.setInt(2, ordid);
                stm.execute();
             } catch (SQLException e) {
                e.printStackTrace();
             }
        }
        
        public static ResultSet addOrderByClient (int uid,int platid,String address) {
            try {
                conn.connect();
                PreparedStatement stm = conn.getConnection().prepareStatement("INSERT INTO orders (uid,platid,address) VALUES (?,?,?);",Statement.RETURN_GENERATED_KEYS);
                stm.setInt(1, uid);
                stm.setInt(2, platid);
                stm.setString(3, address);
                stm.executeUpdate();
                ResultSet rs = stm.getGeneratedKeys();
                if (rs.next()) {
                    // Retrieve the generated ID
                    int generatedId = rs.getInt(1);
                    Statement stmt = conn.getConnection().createStatement();
                    String sql = " SELECT ordid, name as plate,address,price,state FROM orders,plats WHERE orders.platid = plats.platid  AND ordid ="+generatedId+";";
                    ResultSet res = stmt.executeQuery(sql);
                    return res;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }
        public static void disconnect() {
            try {
                conn.disconnect();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    
}
