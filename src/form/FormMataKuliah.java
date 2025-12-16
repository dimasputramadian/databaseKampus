package form;

import koneksi.Koneksi;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseEvent;

public class FormMataKuliah extends JFrame {

    private JTextField txtKodeMK, txtNamaMK, txtSKS;
    private JTable tblMataKuliah;
    private JButton btnSimpan, btnUbah, btnHapus;

    public FormMataKuliah() {
        initComponents();
        setLocationRelativeTo(null);
        tampilData();
        buatMenu();

    }
    
    private void buatMenu() {
    JMenuBar menuBar = new JMenuBar();
    JMenu menu = new JMenu("Menu");

    JMenuItem mDashboard = new JMenuItem("Dashboard");
    JMenuItem mKeluar = new JMenuItem("Keluar");

    mDashboard.addActionListener(e -> {
        new Dashboard().setVisible(true);
        dispose();
    });

    mKeluar.addActionListener(e -> {
        System.exit(0);
    });

    menu.add(mDashboard);
    menu.addSeparator();
    menu.add(mKeluar);

    menuBar.add(menu);
    setJMenuBar(menuBar);
}


    private void initComponents() {
        setTitle("Form Mata Kuliah");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== INPUT =====
        txtKodeMK = new JTextField();
        txtNamaMK = new JTextField();
        txtSKS = new JTextField();

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Input Data"));
        panelForm.add(new JLabel("Kode MK"));
        panelForm.add(txtKodeMK);
        panelForm.add(new JLabel("Nama MK"));
        panelForm.add(txtNamaMK);
        panelForm.add(new JLabel("SKS"));
        panelForm.add(txtSKS);

        // ===== BUTTON =====
        btnSimpan = new JButton("Simpan");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");

        JPanel panelButton = new JPanel();
        panelButton.add(btnSimpan);
        panelButton.add(btnUbah);
        panelButton.add(btnHapus);

        // ===== TABLE =====
        tblMataKuliah = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblMataKuliah);

        // ===== MAIN LAYOUT =====
        setLayout(new BorderLayout(10,10));
        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelButton, BorderLayout.SOUTH);

        // ===== EVENT =====
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());

        tblMataKuliah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                pilihTabel();
            }
        });
    }

    private void simpan() {
        try {
            Connection c = Koneksi.getConnection();
            String sql = "INSERT INTO mata_kuliah VALUES (?,?,?)";
            PreparedStatement p = c.prepareStatement(sql);
            p.setString(1, txtKodeMK.getText());
            p.setString(2, txtNamaMK.getText());
            p.setInt(3, Integer.parseInt(txtSKS.getText()));
            p.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data disimpan");
            tampilData();
            bersih();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void tampilData() {
        DefaultTableModel m = new DefaultTableModel();
        m.addColumn("Kode MK");
        m.addColumn("Nama MK");
        m.addColumn("SKS");

        try {
            Connection c = Koneksi.getConnection();
            ResultSet r = c.createStatement().executeQuery("SELECT * FROM mata_kuliah");
            while (r.next()) {
                m.addRow(new Object[]{
                    r.getString(1),
                    r.getString(2),
                    r.getInt(3)
                });
            }
            tblMataKuliah.setModel(m);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void ubah() {
        try {
            Connection c = Koneksi.getConnection();
            String sql = "UPDATE mata_kuliah SET nama_mk=?, sks=? WHERE kode_mk=?";
            PreparedStatement p = c.prepareStatement(sql);
            p.setString(1, txtNamaMK.getText());
            p.setInt(2, Integer.parseInt(txtSKS.getText()));
            p.setString(3, txtKodeMK.getText());
            p.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data diubah");
            tampilData();
            bersih();
            txtKodeMK.setEditable(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void hapus() {
        try {
            Connection c = Koneksi.getConnection();
            String sql = "DELETE FROM mata_kuliah WHERE kode_mk=?";
            PreparedStatement p = c.prepareStatement(sql);
            p.setString(1, txtKodeMK.getText());
            p.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data dihapus");
            tampilData();
            bersih();
            txtKodeMK.setEditable(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void pilihTabel() {
        int row = tblMataKuliah.getSelectedRow();
        txtKodeMK.setText(tblMataKuliah.getValueAt(row, 0).toString());
        txtNamaMK.setText(tblMataKuliah.getValueAt(row, 1).toString());
        txtSKS.setText(tblMataKuliah.getValueAt(row, 2).toString());
        txtKodeMK.setEditable(false);
    }

    private void bersih() {
        txtKodeMK.setText("");
        txtNamaMK.setText("");
        txtSKS.setText("");
    }

    public static void main(String[] args) {
        new FormMataKuliah().setVisible(true);
    }
}
