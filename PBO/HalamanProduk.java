
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HalamanProduk extends JFrame {

    JTable tabel;
    DefaultTableModel model;

    public HalamanProduk() {
        setTitle("Kasirindo - Kelola Produk");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("DATA PRODUK", JLabel.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 22));

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Produk");
        model.addColumn("Harga");
        model.addColumn("Stok");

        tabel = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tabel);

        JButton tombolKembali = new JButton("Kembali");
        JButton tombolTambah = new JButton("Tambah Produk");
        JButton tombolUbah = new JButton("Ubah Produk");
        JButton tombolHapus = new JButton("Hapus Produk");

        tombolTambah.addActionListener(e -> tambahProduk());
        tombolKembali.addActionListener(e -> dispose());
        tombolUbah.addActionListener(e -> ubahProduk());
        tombolHapus.addActionListener(e -> hapusProduk());

        JPanel panelTombol = new JPanel();
        panelTombol.add(tombolTambah);
        panelTombol.add(tombolUbah);
        panelTombol.add(tombolHapus);
        panelTombol.add(tombolKembali);

        setLayout(new BorderLayout(10, 10));
        add(judul, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelTombol, BorderLayout.SOUTH);

        tampilProduk();
    }

    // THREAD UNTUK MENAMPILKAN DATA PRODUK
    void tampilProduk() {

        new SwingWorker<List<Object[]>, Void>() {

            @Override
            protected List<Object[]> doInBackground() throws Exception {

                List<Object[]> data = new ArrayList<>();

                String sql = "SELECT * FROM produk";

                try (Connection koneksi = Koneksi.getKoneksi();
                     PreparedStatement statement = koneksi.prepareStatement(sql);
                     ResultSet hasil = statement.executeQuery()) {

                    while (hasil.next()) {
                        data.add(new Object[]{
                            hasil.getInt("id_produk"),
                            hasil.getString("nama_produk"),
                            hasil.getDouble("harga"),
                            hasil.getInt("stok")
                        });
                    }
                }

                return data;
            }

            @Override
            protected void done() {
                try {
                    model.setRowCount(0);

                    for (Object[] baris : get()) {
                        model.addRow(baris);
                    }

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Gagal menampilkan produk: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }

    // THREAD UNTUK MENAMBAH PRODUK
    void tambahProduk() {

        JTextField nama = new JTextField();
        JTextField harga = new JTextField();
        JTextField stok = new JTextField();

        Object[] form = {
            "Nama Produk:", nama,
            "Harga:", harga,
            "Stok:", stok
        };

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            form,
            "Tambah Produk",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (pilihan == JOptionPane.OK_OPTION) {

            new SwingWorker<Void, Void>() {

                @Override
                protected Void doInBackground() throws Exception {

                    String sql = "INSERT INTO produk (nama_produk, harga, stok) VALUES (?, ?, ?)";

                    try (Connection koneksi = Koneksi.getKoneksi();
                         PreparedStatement statement = koneksi.prepareStatement(sql)) {

                        statement.setString(1, nama.getText());
                        statement.setDouble(2, Double.parseDouble(harga.getText()));
                        statement.setInt(3, Integer.parseInt(stok.getText()));

                        statement.executeUpdate();
                    }

                    return null;
                }

                @Override
                protected void done() {
                    try {
                        get();

                        JOptionPane.showMessageDialog(
                            HalamanProduk.this,
                            "Produk berhasil ditambahkan!"
                        );

                        tampilProduk();

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(
                            HalamanProduk.this,
                            "Gagal menambahkan produk: " + e.getMessage()
                        );
                    }
                }

            }.execute();
        }
    }

    // THREAD UNTUK MENGUBAH PRODUK
    void ubahProduk() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih produk yang ingin diubah!");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(baris, 0).toString());

        JTextField nama = new JTextField(
            model.getValueAt(baris, 1).toString()
        );

        JTextField harga = new JTextField(
            model.getValueAt(baris, 2).toString()
        );

        JTextField stok = new JTextField(
            model.getValueAt(baris, 3).toString()
        );

        Object[] form = {
            "Nama Produk:", nama,
            "Harga:", harga,
            "Stok:", stok
        };

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            form,
            "Ubah Produk",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (pilihan == JOptionPane.OK_OPTION) {

            new SwingWorker<Void, Void>() {

                @Override
                protected Void doInBackground() throws Exception {

                    String sql = "UPDATE produk SET nama_produk = ?, harga = ?, stok = ? WHERE id_produk = ?";

                    try (Connection koneksi = Koneksi.getKoneksi();
                         PreparedStatement statement = koneksi.prepareStatement(sql)) {

                        statement.setString(1, nama.getText());
                        statement.setDouble(2, Double.parseDouble(harga.getText()));
                        statement.setInt(3, Integer.parseInt(stok.getText()));
                        statement.setInt(4, id);

                        statement.executeUpdate();
                    }

                    return null;
                }

                @Override
                protected void done() {
                    try {
                        get();

                        JOptionPane.showMessageDialog(
                            HalamanProduk.this,
                            "Produk berhasil diubah!"
                        );

                        tampilProduk();

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(
                            HalamanProduk.this,
                            "Gagal mengubah produk: " + e.getMessage()
                        );
                    }
                }

            }.execute();
        }
    }

    // THREAD UNTUK MENGHAPUS PRODUK
    void hapusProduk() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih produk yang ingin dihapus!");
            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Apakah kamu yakin ingin menghapus produk ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {

            new SwingWorker<Void, Void>() {

                @Override
                protected Void doInBackground() throws Exception {

                    String sql = "DELETE FROM produk WHERE id_produk = ?";

                    try (Connection koneksi = Koneksi.getKoneksi();
                         PreparedStatement statement = koneksi.prepareStatement(sql)) {

                        statement.setInt(1, id);
                        statement.executeUpdate();
                    }

                    return null;
                }

                @Override
                protected void done() {
                    try {
                        get();

                        JOptionPane.showMessageDialog(
                            HalamanProduk.this,
                            "Produk berhasil dihapus!"
                        );

                        tampilProduk();

                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(
                            HalamanProduk.this,
                            "Gagal menghapus produk: " + e.getMessage()
                        );
                    }
                }

            }.execute();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HalamanProduk().setVisible(true);
        });
    }
}
