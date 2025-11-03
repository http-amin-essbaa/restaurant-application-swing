import views.Admin;
import views.Client;
import views.Auth;
import javax.swing.*;
import java.awt.*;


public class App {
     public static void main(String[] args) {
      Auth auth = new Auth();

      JFrame frame = new JFrame();
      frame.add(auth.getAuthPanel());
      frame.pack();
      frame.setTitle("Restuarant App Java Swing");
      frame.setSize(800,800);
      frame.setResizable(false);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setVisible(true);
     }
}

