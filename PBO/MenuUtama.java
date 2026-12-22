
import java.awt.*;
import javax.swing.*;

public class MenuUtama extends JFrame {

    public MenuUtama() {
        setTitle("Kasirindo - Aplikasi Kasir");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel judul = new JLabel("KASIRINDO", JLabel.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subjudul = new JLabel(
            "Sistem Informasi Kasir", JLabel.CENTER
        );
        subjudul.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton tombolProduk = new JButton("Kelola Produk");
        JButton tombolTransaksi = new JButton("Transaksi");
        JButton tombolKeluar = new JButton("Keluar");

        // Membuka halaman produk
        tombolProduk.addActionListener(e -> {
            new HalamanProduk().setVisible(true);
        });

        // Membuka halaman transaksi
        tombolTransaksi.addActionListener(e -> {
            new halamantransaksi().setVisible(true);
        });

        // Keluar dari aplikasi
        tombolKeluar.addActionListener(e -> {
            dispose();
        });

        JPanel panelJudul = new JPanel(new GridLayout(2, 1));
        panelJudul.add(judul);
        panelJudul.add(subjudul);

        JPanel panelMenu = new JPanel();
        panelMenu.add(tombolProduk);
        panelMenu.add(tombolTransaksi);
        panelMenu.add(tombolKeluar);

        add(panelJudul, BorderLayout.NORTH);
        add(panelMenu, BorderLayout.CENTER);
    }

    public static void main(String[] args) {

        // Menjalankan pengecekan koneksi menggunakan Thread
        new thread().start();

        SwingUtilities.invokeLater(() -> {
            new MenuUtama().setVisible(true);
        });
    }
}
