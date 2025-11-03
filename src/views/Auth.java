package views;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;
import modules.Users;
import controllers.UserController;

public class Auth {
    // final private Font mainFont=new Font("segoe print",Font.BOLD,18);
    JTextField tfUsername;
    JPasswordField tfPassword;

    public  JPanel getAuthPanel(){
        // *********FORM*//
        JLabel lbLoginForm=new JLabel("Login Form",SwingConstants.CENTER);

        JLabel lbUsername=new JLabel("Username");
        
        tfUsername=new JTextField();
       
        JLabel lbpassword=new JLabel("Password");
        
        tfPassword=new JPasswordField();
        //************  --FORM ---     ****************** */
         JPanel maiPanel = new JPanel(new BorderLayout()) ;
         JPanel contPanel = new JPanel();
         CardLayout card = new CardLayout();
         contPanel.setLayout(card);
        JPanel formJPanel=new JPanel();
        formJPanel.setLayout(new GridLayout(0,1,0,0));
        formJPanel.setBorder(BorderFactory.createEmptyBorder(200, 200, 30, 200));
        formJPanel.add(lbLoginForm);
        formJPanel.add(lbUsername);
        formJPanel.add(tfUsername);
        formJPanel.add(lbpassword);
        formJPanel.add(tfPassword);

         // logout
         JPanel logoutPanel = new JPanel();
         JButton logout = new JButton("Logout");
         logoutPanel.add(logout);
         logoutPanel.setVisible(false);
         // logout action
         logout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                card.show(contPanel, "auth");
                logoutPanel.setVisible(false);
            }
         });


          // *********************buttons Panel///
          JButton btnLogin=new JButton("Login");
          btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username=tfUsername.getText();
                String password=String.valueOf(tfPassword.getPassword());
                UserController user=Users.getAuthenticateUser(username,password);
                if (user!=null) {
                   System.out.println(user.uid);
                   if (user.role.equals("admin")) {
                     card.show(contPanel, "admin");
                    }
                    else {
                        contPanel.add(Client.clientPanel(user.uid),"client");
                        card.show(contPanel, "client");
                    }
                    logoutPanel.setVisible(true);
                }else{
                    JOptionPane.showInputDialog(Auth.this," username or Password invalid");
                    
                }
                
            }
            
        });
         //*       cancel btn */
         JButton btnRegister=new JButton("Register");
         btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username=tfUsername.getText();
                String password=String.valueOf(tfPassword.getPassword());
                UserController user=Users.getAuthenticateUser(username,password);

                if (user==null) {
                    if (!username.equals(password)) {
                        Users.setUserAuth(username, password);
                        UserController user2=Users.getAuthenticateUser(username,password);
                        card.show(contPanel, "client");
                        // dispose();
                    }else{
                        // JOptionPane.showMessageDialog(Loginform.this," username and Password are the same ", "Try again", JOptionPane.ERROR_MESSAGE);
                        JOptionPane.showInputDialog(Auth.this," username and Password are the same");

                    }
                    
                }else{
                    // JOptionPane.showMessageDialog(Loginform.this," Profile  existed ", "Do the Login ", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showInputDialog(Auth.this," Profile existed");
                }

            }
        });

        JPanel buttonsPanel=new JPanel();
        // buttonsPanel.setLayout(new GridLayout(1,2,10,0));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 30, 50));

        buttonsPanel.add(btnRegister);
        buttonsPanel.add(btnLogin);

        //******************* */
        JPanel authPanel=new JPanel();
        authPanel.setLayout(new GridLayout(2,0,10,0));
       

        authPanel.add(formJPanel,BorderLayout.NORTH);
        authPanel.add(buttonsPanel,BorderLayout.SOUTH);
        contPanel.add(authPanel,"auth");
        contPanel.add(Admin.adminPanel(),"admin");
        maiPanel.add(logoutPanel,BorderLayout.SOUTH);
        maiPanel.add(contPanel);
        return  maiPanel;
}
}