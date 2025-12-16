package form;

import koneksi.Koneksi;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReadMahasiswa extends JFrame {

    private JTable tblMahasiswa;

    public ReadMahasiswa() {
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
        setTitle("Data Mahasiswa");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("DATA MAHASISWA", SwingConstants.CENTER);
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));

        tblMahasiswa = new JTable();
        JScrollPane scroll = new JScrollPane(tblMahasiswa);

        setLayout(new BorderLayout(10,10));
        add(judul, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    // ===== TAMPIL DATA =====
    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("NIM");
        model.addColumn("Nama");
        model.addColumn("Telpon");
        model.addColumn("Jurusan");
        model.addColumn("Tempat Lahir");
        model.addColumn("Tanggal Lahir");
        model.addColumn("Jenis Kelamin");

        try {
            Connection con = Koneksi.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM mahasiswa");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("telpon"),
                    rs.getString("jurusan"),
                    rs.getString("tempat_lahir"),
                    rs.getDate("tanggal_lahir"),
                    rs.getString("jenis_kelamin")
                });
            }

            tblMahasiswa.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ReadMahasiswa().setVisible(true);
    }
}
