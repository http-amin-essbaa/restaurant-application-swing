package modules;
import db.*;
import java.sql.*;
import controllers.UserController;

public class Users {

    static Conn conn=new Conn();

        public ResultSet getAllUsers() throws SQLException {
            try {
                conn.connect();
                Statement stm=conn.getConnection().createStatement();
                String sql="select * from users";
                ResultSet res=stm.executeQuery(sql);
                return res;
            } catch (Exception e) {
                e.printStackTrace();
            }finally {
                conn.disconnect();;
            }
            return null;
        }

        public ResultSet setUser(String username,String password)  throws SQLException{
            try {
                conn.connect();
                PreparedStatement stm=conn.getConnection().prepareStatement("insert into users(username,password) VALUES(?,?)");
                stm.setString(1, username);
                stm.setString(2, password);
                ResultSet res=stm.executeQuery();
                return res;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                conn.disconnect();
            }
            return null;
        }
        
        public static int getUser(String username,String password)  throws SQLException{
            int id=-1;
            try {
                conn.connect();
                PreparedStatement stm=conn.getConnection().prepareStatement("SELECT * FROM users WHERE username = ? AND password = ?");
                stm.setString(0, username);
                stm.setString(1, password);
                ResultSet res=stm.executeQuery();
                while (res.next()) {
                    id = res.getInt("uid"); 
                }
                if (id != -1) {
                    return id;
                } else {
                    return -1;
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            } finally {
                conn.disconnect();
            }
           
        }

        public static UserController getAuthenticateUser(String username,String password){
            UserController user=null;
           
            try {
                conn.connect();
                PreparedStatement stmt = conn.getConnection().prepareStatement("SELECT * FROM users WHERE username=? AND password=?;");
                stmt.setString(1, username);
                stmt.setString(2, password);
                ResultSet res=stmt.executeQuery();
                if(res.next()){
                    user=new UserController();
                    user.uid=res.getString("uid");
                    user.username=res.getString("username");
                    user.password=res.getString("password");
                    user.role=res.getString("role");
                }else{
                    return null;
                }
                stmt.close();
                
            } catch (Exception e) {
                e.getStackTrace();
            }
           return user;
           
        }

        @SuppressWarnings("unused")
        public static void setUserAuth(String username, String password) {
            
            try {
        
                conn.connect();
                PreparedStatement stm = conn.getConnection().prepareStatement("INSERT INTO users(username,password) VALUES(?,?);");
                stm.setString(1, username);
                stm.setString(2, password);
                stm.executeUpdate();
        
            } catch (Exception e) {
                e.printStackTrace();
            }
    }

  

    }
