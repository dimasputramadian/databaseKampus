package form;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Dashboard");
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // ===== PANEL HEADER =====
        JPanel header = new JPanel(null);
        header.setBounds(0, 0, 550, 140);
        header.setBackground(new Color(0, 102, 153));
        add(header);

        // ===== LOGO =====
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/uin.png"));
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(img));
        lblLogo.setBounds(235, 10, 80, 80);
        header.add(lblLogo);

        // ===== JUDUL =====
        JLabel lblTitle = new JLabel("DATABASE UIN JAKARTA", SwingConstants.CENTER);
        lblTitle.setBounds(75, 95, 400, 30);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.add(lblTitle);

        // ===== BUTTON MAHASISWA =====
        JButton btnMahasiswa = new JButton("Data Mahasiswa");
        btnMahasiswa.setBounds(175, 170, 200, 45);
        btnMahasiswa.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(btnMahasiswa);

        // ===== BUTTON MATA KULIAH =====
        JButton btnMatakuliah = new JButton("Data Mata Kuliah");
        btnMatakuliah.setBounds(175, 230, 200, 45);
        btnMatakuliah.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(btnMatakuliah);

        btnMahasiswa.addActionListener(e -> {
            new FormMahasiswa().setVisible(true);
            dispose();
        });

        btnMatakuliah.addActionListener(e -> {
            new FormMataKuliah().setVisible(true);
            dispose();
        });

        // ===== MENU BAR =====
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem dashboard = new JMenuItem("Dashboard");
        JMenu tambahData = new JMenu("Tambah Data");
        JMenu lihatData = new JMenu("Lihat Data");
        JMenuItem keluar = new JMenuItem("Keluar");

        JMenuItem tambahMahasiswa = new JMenuItem("Mahasiswa");
        JMenuItem tambahMataKuliah = new JMenuItem("Mata Kuliah");

        JMenuItem lihatMahasiswa = new JMenuItem("Mahasiswa");
        JMenuItem lihatMataKuliah = new JMenuItem("Mata Kuliah");

        tambahData.add(tambahMahasiswa);
        tambahData.add(tambahMataKuliah);

        lihatData.add(lihatMahasiswa);
        lihatData.add(lihatMataKuliah);

        menu.add(dashboard);
        menu.add(tambahData);
        menu.add(lihatData);
        menu.addSeparator();
        menu.add(keluar);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        // ===== EVENT MENU =====
        dashboard.addActionListener(e -> {
            new Dashboard().setVisible(true);
            dispose();
        });

        tambahMahasiswa.addActionListener(e -> {
            new FormMahasiswa().setVisible(true);
            dispose();
        });

        tambahMataKuliah.addActionListener(e -> {
            new FormMataKuliah().setVisible(true);
            dispose();
        });

        lihatMahasiswa.addActionListener(e -> {
            new ReadMahasiswa().setVisible(true);
            dispose();
        });

        lihatMataKuliah.addActionListener(e -> {
            new ReadMataKuliah().setVisible(true);
            dispose();
        });

        keluar.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dashboard().setVisible(true));
    }
}
