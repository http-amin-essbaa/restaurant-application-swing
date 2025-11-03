package views;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import assets.ExportTableToCSVFile;
import controllers.OrdersControllers;
import controllers.PlatesControllers;
import controllers.UserController;

import java.awt.event.*;
import java.awt.*;


public class Client {
   public static  JPanel clientPanel(String uid) {
    // main panel
    JPanel panel = new JPanel(new BorderLayout());
    //   content
    CardLayout cardLayout = new CardLayout();
    JPanel panelContent = new JPanel(cardLayout);
    JPanel panelContent1 = new JPanel();
    JPanel panelContent2 = new JPanel();
    //  content => orders => table   
    JLabel tableOrdersLabel = new JLabel("Select a Order :");
    tableOrdersLabel.setPreferredSize(new Dimension(600,50));
    String[] headers = {"Index","Plate","Adress","Price","State"};
    DefaultTableModel modelOrders = new DefaultTableModel(OrdersControllers.getOrdersByClient(uid),headers);
    JTable ordersTable = new JTable(modelOrders);
    ordersTable.setRowHeight(40);
    ordersTable.setShowGrid(true);
    ordersTable.setShowVerticalLines(true);
    JScrollPane ordersPane = new  JScrollPane(ordersTable); 
    ordersPane.setPreferredSize(new Dimension(600, 300));
    panelContent2.add(tableOrdersLabel);
    panelContent2.add(ordersPane);
     // content => orders  => search 
     JPanel ordersControllers = new JPanel();
     ordersControllers.setPreferredSize(new Dimension(600,50));
     JTextField search2 = new JTextField("Search...");
     search2.setPreferredSize(new Dimension(200,30));
     JLabel label1 = new JLabel("Filter: ");
     ordersControllers.add(label1);
     ordersControllers.add(search2);
   panelContent2.add(ordersControllers);
   search2.addKeyListener(new KeyAdapter() {
     public void keyTyped(KeyEvent e) {
          String text = search2.getText();
         TableRowSorter<DefaultTableModel> rowSorter = new TableRowSorter<>((DefaultTableModel) ordersTable.getModel());
         ordersTable.setRowSorter(rowSorter);
         if (text.trim().length() == 0) {
             rowSorter.setRowFilter(null);
         } else {
             rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
         }

     }
 });
    // content => orders => Cancel order in processing
    JPanel cancelPanel = new JPanel();
    JLabel cancelLabel = new JLabel("Cancel orders in processing :");
    JButton cancel = new JButton("Cancel");
    cancelPanel.add(cancelLabel);
    cancelPanel.add(cancel);
    panelContent2.add(cancelPanel);
    cancelPanel.setVisible(false);
    // Add row selection listener
    ListSelectionModel selectionModel1 = ordersTable.getSelectionModel();
    selectionModel1.addListSelectionListener(new ListSelectionListener() {
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = ordersTable.getSelectedRow();
                if (selectedRow != -1) {
                    cancelPanel.setVisible(true);                   
                }
            }
           }
       });
    // cancel action
    cancel.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
                int row = ordersTable.getSelectedRow();
                if(row != -1 ) {
                    if(modelOrders.getValueAt(row, 4).equals("In processing...")) {
                        String ordidStr =  (String) modelOrders.getValueAt(row, 0);
                        int ordid = Integer.parseInt(ordidStr);
                        OrdersControllers.changeOrderState(ordid,"refuse");
                        modelOrders.setValueAt("Canceled", row, 4);
                        ordersTable.clearSelection();
                        JOptionPane.showMessageDialog(cancelPanel, "Your Order Canceled Successfully!");
                        cancelPanel.setVisible(false);
                }
                else {
                    JOptionPane.showMessageDialog(cancel, "Most Order be In processing to be able cancel it!");
                }
            }
            
        }
    });
     // content => plates => table
     JLabel tableLabel = new JLabel("Select a Plate :");
     tableLabel.setPreferredSize(new Dimension(600,50));
     String[] headersPlates = {"Index","Plate","Description","Price"};
     DefaultTableModel modelPlates = new DefaultTableModel(PlatesControllers.getAllPlates(),headersPlates);
     JTable platesTable = new JTable(modelPlates);
     platesTable.setRowHeight(40);
     platesTable.setShowGrid(true);
     platesTable.setShowVerticalLines(true);
     JScrollPane platesPane = new  JScrollPane(platesTable); 
     platesPane.setPreferredSize(new Dimension(600, 300));
     panelContent1.add(tableLabel);
     panelContent1.add(platesPane);
     // plates => content => search + Export Menu button
     JPanel platesControllers = new JPanel();
     platesControllers.setPreferredSize(new Dimension(600,50));
     JTextField search = new JTextField("Search...");
     search.setPreferredSize(new Dimension(200,30));
     JLabel label2 = new JLabel("Filter: ");
     JButton exportMenu = new JButton("Export Menu");
     platesControllers.add(label2);
     platesControllers.add(search);
     platesControllers.add(exportMenu);
   panelContent1.add(platesControllers);
   search.addKeyListener(new KeyAdapter() {
     public void keyTyped(KeyEvent e) {
          String text = search.getText();
         TableRowSorter<DefaultTableModel> rowSorter = new TableRowSorter<>((DefaultTableModel) platesTable.getModel());
         platesTable.setRowSorter(rowSorter);
         if (text.trim().length() == 0) {
             rowSorter.setRowFilter(null);
         } else {
             rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
         }

     }
 });
     //export menu action
     exportMenu.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            ExportTableToCSVFile.exportToXLS(platesTable);
     }});  
     // content => plates => makeOrder
     JPanel makeOrder = new JPanel();
     makeOrder.setPreferredSize(new Dimension(300,150));
     JTextArea address = new JTextArea("Enter your address...");
     address.setPreferredSize(new Dimension(300,80));
     JButton buy = new JButton("Make Your Order");
     makeOrder.add(address);
     makeOrder.add(buy);
     panelContent1.add(makeOrder);
     makeOrder.setVisible(false);
     // Add row selection listener
     ListSelectionModel selectionModel = platesTable.getSelectionModel();
     selectionModel.addListSelectionListener(new ListSelectionListener() {
         public void valueChanged(ListSelectionEvent e) {
             if (!e.getValueIsAdjusting()) {
                 int selectedRow = platesTable.getSelectedRow();
                 if (selectedRow != -1) {
                     makeOrder.setVisible(true);                   
                 }
             }
            }
        });
    // buy action
    buy.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            if(!address.getText().equals("Enter your address...")) {
                int row = platesTable.getSelectedRow();
                if(row != -1) {
                    System.out.println(uid);
                    String[] newOrder = OrdersControllers.addOrderByClient(uid,(String) modelPlates.getValueAt(row, 0),address.getText());
                    modelOrders.addRow(newOrder);
                    platesTable.clearSelection();
                    JOptionPane.showMessageDialog(makeOrder, "Your Order Added Successfully!");
                    makeOrder.setVisible(false);
                }
            }
            else {
                JOptionPane.showMessageDialog(buy, "Most Enter Address first!");
            }
        }
    });
    
    //   menu
      JPanel panelBar = new JPanel();
      panelBar.setPreferredSize(new Dimension(100,60));
      JButton orders = new JButton("My orders");
      JButton plates = new JButton("plates");
      panelBar.add(plates);
      panelBar.add(orders);
      // active by default plates
      plates.setSelected(true);
      cardLayout.show(panelContent, "panelContent1");
      // ActionListener to switch the active menu item when "Plates" is selected
      plates.addActionListener(new ActionListener() {
        // @Override
        public void actionPerformed(ActionEvent e) {
            orders.setSelected(false);
            plates.setSelected(true);
            cardLayout.show(panelContent, "panelContent1");
           }
       }); 
       //  ActionListener to switch the active menu item when "Plates" is selected
       orders.addActionListener(new ActionListener() {
           // @Override
           public void actionPerformed(ActionEvent e) {
               plates.setSelected(false);
               orders.setSelected(true);
               cardLayout.show(panelContent, "panelContent2");
        }
    }); 
      panel.add(panelBar,BorderLayout.NORTH);
      panelContent.add(panelContent1,"panelContent1");
      panelContent.add(panelContent2,"panelContent2");
      panel.add(panelContent,BorderLayout.CENTER);
      return panel;
   }
}

