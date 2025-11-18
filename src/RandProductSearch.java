import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RandProductSearch extends JFrame {
    private JTextField searchField;
    private JTextArea resultArea;
    private JButton searchButton;
    private RandomAccessFile raf;

    private static final int RECORD_SIZE = 35 + 75 + 6 + 10;

    public RandProductSearch() {
        super("RandProductSearch");

        try {
            raf = new RandomAccessFile("products.dat", "r");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "File error: " + e.getMessage());
            System.exit(1);
        }

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Search Name:"));
        searchField = new JTextField(20);
        topPanel.add(searchField);

        searchButton = new JButton("Search");
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchRecords();
            }
        });

        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void searchRecords() {
        try {
            raf.seek(0);
            resultArea.setText("");
            String search = searchField.getText().trim().toLowerCase();

            byte[] buffer = new byte[RECORD_SIZE];
            while (raf.read(buffer) != -1) {
                String record = new String(buffer);
                String name = record.substring(0, 35).trim();
                String desc = record.substring(35, 110).trim();
                String id = record.substring(110, 116).trim();
                double cost = Double.parseDouble(record.substring(116, 126).trim());

                if (name.toLowerCase().contains(search)) {
                    resultArea.append("ID: " + id + ", Name: " + name +
                            ", Desc: " + desc + ", Cost: " + cost + "\n");
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}