package views;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import assets.ExportTableToCSVFile;
import controllers.OrdersControllers;
import controllers.PlatesControllers;

import java.awt.event.*;
import java.awt.*;


public class Admin {
   public static  JPanel adminPanel() {
    // main panel
      JPanel panel = new JPanel(new BorderLayout());
      //   content
        CardLayout cardLayout = new CardLayout();
        JPanel panelContent = new JPanel(cardLayout);
        JPanel panelContent1 = new JPanel();
        JPanel panelContent2 = new JPanel();
        // orders => content=> table
        String[] headers = {"ID","Plate","Client","Adress","Price","State"};
        DefaultTableModel model = new DefaultTableModel(OrdersControllers.getAllOrders(),headers);
        JTable ordersTable = new JTable(model);
        ordersTable.setRowHeight(40);
        ordersTable.setShowGrid(true);
        ordersTable.setShowVerticalLines(true);
        JScrollPane ordersPane = new  JScrollPane(ordersTable); 
        ordersPane.setPreferredSize(new Dimension(600, 300));
        panelContent1.add(ordersPane);
        //  orders => content => btns
        JPanel tableControllers = new JPanel(new GridLayout(2,1));       
        JPanel btnsPanel = new JPanel();
        JLabel label = new JLabel("Select order then confirm/refuse it",JLabel.CENTER);
        tableControllers.add(label);
        JButton confirm = new JButton("Confirm");
        JButton refuse = new JButton("Refuse");
        JButton exportOrders = new JButton("Export Orders");
        JPanel exportPanel = new JPanel();
        exportPanel.setPreferredSize(new Dimension(600,40));
        btnsPanel.add(confirm);
        btnsPanel.add(refuse);
        exportPanel.add(exportOrders);
        panelContent1.add(exportPanel);
        tableControllers.add(btnsPanel);
        panelContent1.add(tableControllers);
        // actions
        confirm.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                int order = ordersTable.getSelectedRow();
                if (order != -1) {
                    String strid = (String) ordersTable.getValueAt(order, 0);
                    int id = Integer.parseInt(strid);
                    OrdersControllers.changeOrderState(id,"confirm");
                    model.setValueAt("confirm", order, 5);
                }
             }
        });
        refuse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int order = ordersTable.getSelectedRow();
                if (order != -1) {
                    String strid = (String) ordersTable.getValueAt(order, 0);
                    int id = Integer.parseInt(strid);
                    OrdersControllers.changeOrderState(id,"refuse");
                    model.setValueAt("refuse", order, 5);
                }
            }
        });
        exportOrders.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ExportTableToCSVFile.exportToXLS(ordersTable);
            }
        });
        // plates => edit and add comps group
        JPanel nestedPanel = new JPanel();
        JPanel btnsPanel2 = new JPanel();
        CardLayout btns = new CardLayout();
        btnsPanel2.setLayout(btns);
        JPanel btnsPanel21 = new JPanel(); 
        nestedPanel.setPreferredSize(new Dimension(300,280));
        JLabel namLabel = new JLabel("Plate:",JLabel.LEFT);
        JLabel DesLabel = new JLabel("Description:",JLabel.LEFT);
        JLabel PriLabel = new JLabel("Price:",JLabel.LEFT);
        JTextField plate = new JTextField("Enter plate name...");
        plate.setPreferredSize(new Dimension(300,40));
        JTextArea description = new JTextArea("Enter plate description...");
        description.setPreferredSize(new Dimension(300,80));
        JTextField price = new JTextField("Enter plate price $...");
        price.setPreferredSize(new Dimension(300,40));
        JButton addBtn = new JButton("+Add");
        JButton editBtn = new JButton("Edit");
        JButton resetBtn = new JButton("Reset");
        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setVisible(false);
        nestedPanel.add(namLabel);
        nestedPanel.add(plate);
        nestedPanel.add(DesLabel);
        nestedPanel.add(description);
        nestedPanel.add(PriLabel);
        nestedPanel.add(price);
        btnsPanel2.add(addBtn,"add");
        btnsPanel21.add(editBtn);
        btnsPanel21.add(resetBtn);
        btnsPanel2.add(btnsPanel21,"edit");
        nestedPanel.add(btnsPanel2);
        panelContent2.add(nestedPanel);
        // plates => content => table
        String[] headersPlates = {"ID","Plate","Description","Price"};
        DefaultTableModel modelPlates = new DefaultTableModel(PlatesControllers.getAllPlates(),headersPlates);
        JTable platesTable = new JTable(modelPlates);
        platesTable.setRowHeight(40);
        platesTable.setShowGrid(true);
        platesTable.setShowVerticalLines(true);
        JScrollPane platesPane = new  JScrollPane(platesTable); 
        platesPane.setPreferredSize(new Dimension(600, 300));
        panelContent2.add(platesPane);
        // price validation
        price.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!((c >= '0' && c <= '9') || c == '.' ||
                c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE)) {
              e.consume(); 
          }
            }
        });
        // reset action
        resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                plate.setText(null);
                description.setText(null);
                price.setText(null);
                btns.show(btnsPanel2, "add");
                platesTable.clearSelection();
                deleteBtn.setVisible(false);
            }
        });
        // add action 
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id = PlatesControllers.addPlate(plate.getText(), description.getText(), price.getText());
                modelPlates.setValueAt(id+"",0,0);
                modelPlates.setValueAt(plate.getText(), 0, 1);
                modelPlates.setValueAt(description.getText(), 0, 2);
                modelPlates.setValueAt(price.getText()+"$", 0, 3);
                plate.setText(null);
                description.setText(null);
                price.setText(null);
            }
        });
        // edit action
        editBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = platesTable.getSelectedRow();
                if (row != -1) {
                    PlatesControllers.editPlate((String) modelPlates.getValueAt(row, 0),plate.getText(), description.getText(), price.getText());
                    modelPlates.setValueAt(plate.getText(), 0, 1);
                    modelPlates.setValueAt(description.getText(), 0, 2);
                    modelPlates.setValueAt(price.getText()+"$", 0, 3);
                    plate.setText(null);
                    description.setText(null);
                    price.setText(null);   
                    platesTable.clearSelection();
                    deleteBtn.setVisible(false);                
                }
            }
        });
         // Add row selection listener
        ListSelectionModel selectionModel = platesTable.getSelectionModel();
        selectionModel.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = platesTable.getSelectedRow();
                    if (selectedRow != -1) {
                        plate.setText((String) modelPlates.getValueAt(selectedRow, 1));
                        description.setText((String) modelPlates.getValueAt(selectedRow, 2));
                        String priceString = (String) modelPlates.getValueAt(selectedRow, 3);
                        price.setText(priceString.substring(0,priceString.length()-1));
                        btns.show(btnsPanel2, "edit");
                        deleteBtn.setVisible(true);
                    }
                }
            }
        });
        // plates => content => search + delete button
        JPanel platesControllers = new JPanel();
        JTextField search = new JTextField("Search...");
        search.setPreferredSize(new Dimension(200,30));
        JLabel label2 = new JLabel("Filter: ");
        platesControllers.add(label2);
        platesControllers.add(search);
        platesControllers.add(deleteBtn);
        panelContent2.add(platesControllers);
        // delete action 
        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = platesTable.getSelectedRow();
                if (row != -1) {
                    PlatesControllers.deletePlate((String) modelPlates.getValueAt(row, 0));
                    modelPlates.removeRow(row);
                    deleteBtn.setVisible(false);
                    plate.setText(null);
                    description.setText(null);
                    price.setText(null);
                    btns.show(btnsPanel2, "add");                   
                }
            }
        });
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
    //   menu
      JPanel panelBar = new JPanel();
      panelBar.setPreferredSize(new Dimension(100,60));
      JButton orders = new JButton("orders");
      JButton plates = new JButton("plates");
      panelBar.add(orders);
      panelBar.add(plates);
      // active by default orders
      orders.setSelected(true);
      cardLayout.show(panelContent, "panelContent1");
      // ActionListener to switch the active menu item when "Plates" is selected
      plates.addActionListener(new ActionListener() {
        // @Override
        public void actionPerformed(ActionEvent e) {
            orders.setSelected(false);
            plates.setSelected(true);
            cardLayout.show(panelContent, "panelContent2");
           }
       }); 
       //  ActionListener to switch the active menu item when "Plates" is selected
       orders.addActionListener(new ActionListener() {
           // @Override
           public void actionPerformed(ActionEvent e) {
               plates.setSelected(false);
               orders.setSelected(true);
               cardLayout.show(panelContent, "panelContent1");
        }
    }); 
      panel.add(panelBar,BorderLayout.NORTH);
      panelContent.add(panelContent1,"panelContent1");
      panelContent.add(panelContent2,"panelContent2");
      panel.add(panelContent,BorderLayout.CENTER);
      return panel;
   }
}
