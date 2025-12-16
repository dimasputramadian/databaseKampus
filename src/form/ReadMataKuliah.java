package form;

import koneksi.Koneksi;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReadMataKuliah extends JFrame {

    private JTable tblMataKuliah;

    public ReadMataKuliah() {
        initComponents();
        setLocationRelativeTo(null);
        tampilData();
        buatMenu();
    }

    // ===== MENU =====
    private void buatMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem mDashboard = new JMenuItem("Dashboard");
        JMenuItem mKeluar = new JMenuItem("Keluar");

        mDashboard.addActionListener(e -> {
            new Dashboard().setVisible(true);
            dispose();
        });

        mKeluar.addActionListener(e -> System.exit(0));

        menu.add(mDashboard);
        menu.addSeparator();
        menu.add(mKeluar);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    // ===== UI =====
    private void initComponents() {
        setTitle("Data Mata Kuliah");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("DATA MATA KULIAH", SwingConstants.CENTER);
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));

        tblMataKuliah = new JTable();
        JScrollPane scroll = new JScrollPane(tblMataKuliah);

        setLayout(new BorderLayout(10,10));
        add(judul, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    // ===== TAMPIL DATA =====
    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Kode MK");
        model.addColumn("Nama Mata Kuliah");
        model.addColumn("SKS");

        try {
            Connection con = Koneksi.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM mata_kuliah");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("kode_mk"),
                    rs.getString("nama_mk"),
                    rs.getInt("sks")
                });
            }

            tblMataKuliah.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ReadMataKuliah().setVisible(true);
    }
}
