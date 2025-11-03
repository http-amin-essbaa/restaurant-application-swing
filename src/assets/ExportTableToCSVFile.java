package assets;

import javax.swing.*;
import java.io.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ExportTableToCSVFile {

    public static void exportToXLS(JTable table) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Excel File");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Excel Files", "csv"));

        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();

            if (!filePath.toLowerCase().endsWith(".csv")) {
                filePath += ".csv"; // Ensure the file extension is ".csv"
            }

            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));

                // Write table headers
                for (int i = 0; i < table.getColumnCount(); i++) {
                    writer.write(escapeSpecialCharacters(table.getColumnName(i)));
                    if (i < table.getColumnCount() - 1) {
                        writer.write(",");
                    }
                }
                writer.write("\n");

                // Write table data
                for (int row = 0; row < table.getRowCount(); row++) {
                    for (int col = 0; col < table.getColumnCount(); col++) {
                        writer.write(escapeSpecialCharacters(table.getValueAt(row, col).toString()));
                        if (col < table.getColumnCount() - 1) {
                            writer.write(",");
                        }
                    }
                    writer.write("\n");
                }

                writer.close();

                JOptionPane.showMessageDialog(table, "Export successful!");

            } catch (IOException e) {
                JOptionPane.showMessageDialog(table, "Error exporting to Excel: " + e.getMessage());
            }
        }
    }

    private static String escapeSpecialCharacters(String value) {
        // If the value contains a comma, enclose it in double quotes
        if (value.contains(",")) {
            return "\"" + value + "\"";
        } else {
            return value;
        }
    }
}
