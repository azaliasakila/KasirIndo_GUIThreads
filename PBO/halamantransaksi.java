
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class halamantransaksi extends JFrame {

    JComboBox<DataProduk> pilihanProduk;
    JTextField jumlah;
    JTable tabel;
    DefaultTableModel model;
    JLabel total;

    ArrayList<DataKeranjang> keranjang = new ArrayList<>();

    class DataProduk {
        int id;
        String nama;
        double harga;
        int stok;

        DataProduk(int id, String nama, double harga, int stok) {
            this.id = id;
            this.nama = nama;
            this.harga = harga;
            this.stok = stok;
        }

        public String toString() {
            return nama + " (Stok: " + stok + ")";
        }
    }

    class DataKeranjang {
        int idProduk;
        String nama;
        double harga;
        int jumlah;
        double subtotal;

        DataKeranjang(int idProduk, String nama, double harga,
                      int jumlah, double subtotal) {
            this.idProduk = idProduk;
            this.nama = nama;
            this.harga = harga;
            this.jumlah = jumlah;
            this.subtotal = subtotal;
        }
    }

    public halamantransaksi() {
        setTitle("Kasirindo - Transaksi");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel judul = new JLabel("TRANSAKSI PENJUALAN", JLabel.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 22));

        pilihanProduk = new JComboBox<>();
        jumlah = new JTextField(10);

        tampilPilihanProduk();

        JPanel panelInput = new JPanel();

        panelInput.add(new JLabel("Produk:"));
        panelInput.add(pilihanProduk);
        panelInput.add(new JLabel("Jumlah:"));
        panelInput.add(jumlah);

        model = new DefaultTableModel();
        model.addColumn("Nama Produk");
        model.addColumn("Harga");
        model.addColumn("Jumlah");
        model.addColumn("Subtotal");

        tabel = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tabel);

        total = new JLabel("Total: Rp0");
        total.setFont(new Font("Arial", Font.BOLD, 18));

        JButton tombolTambah = new JButton("Tambah ke Keranjang");
        JButton tombolSimpan = new JButton("Simpan Transaksi");
        JButton tombolKembali = new JButton("Kembali");

        JPanel panelBawah = new JPanel();

        panelBawah.add(total);
        panelBawah.add(tombolTambah);
        panelBawah.add(tombolSimpan);
        panelBawah.add(tombolKembali);

        setLayout(new BorderLayout(10, 10));

        add(judul, BorderLayout.NORTH);
        add(panelInput, BorderLayout.BEFORE_FIRST_LINE);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        tombolTambah.addActionListener(e -> tambahKeranjang());
        tombolSimpan.addActionListener(e -> simpanTransaksi());
        tombolKembali.addActionListener(e -> dispose());
    }

    // THREAD UNTUK MENGAMBIL PILIHAN PRODUK
    void tampilPilihanProduk() {

        new SwingWorker<ArrayList<DataProduk>, Void>() {

            @Override
            protected ArrayList<DataProduk> doInBackground()
                    throws Exception {

                ArrayList<DataProduk> data = new ArrayList<>();

                String sql = "SELECT * FROM produk";

                try (Connection koneksi = Koneksi.getKoneksi();
                     PreparedStatement statement =
                         koneksi.prepareStatement(sql);
                     ResultSet hasil = statement.executeQuery()) {

                    while (hasil.next()) {
                        data.add(new DataProduk(
                            hasil.getInt("id_produk"),
                            hasil.getString("nama_produk"),
                            hasil.getDouble("harga"),
                            hasil.getInt("stok")
                        ));
                    }
                }

                return data;
            }

            @Override
            protected void done() {
                try {
                    pilihanProduk.removeAllItems();

                    for (DataProduk produk : get()) {
                        pilihanProduk.addItem(produk);
                    }

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        halamantransaksi.this,
                        "Gagal mengambil data produk: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }

    // MENAMBAHKAN PRODUK KE KERANJANG
    void tambahKeranjang() {

        DataProduk produk =
            (DataProduk) pilihanProduk.getSelectedItem();

        if (produk == null) {
            JOptionPane.showMessageDialog(this,
                "Belum ada produk yang tersedia!");
            return;
        }

        try {
            int jumlahBeli = Integer.parseInt(jumlah.getText());

            if (jumlahBeli <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Jumlah harus lebih dari 0!");
                return;
            }

            int jumlahDiKeranjang = 0;

            for (DataKeranjang item : keranjang) {
                if (item.idProduk == produk.id) {
                    jumlahDiKeranjang += item.jumlah;
                }
            }

            if (jumlahDiKeranjang + jumlahBeli > produk.stok) {
                JOptionPane.showMessageDialog(this,
                    "Stok produk tidak mencukupi!");
                return;
            }

            double subtotal = produk.harga * jumlahBeli;

            DataKeranjang itemBaru = null;

            for (DataKeranjang item : keranjang) {
                if (item.idProduk == produk.id) {
                    item.jumlah += jumlahBeli;
                    item.subtotal += subtotal;
                    itemBaru = item;
                    break;
                }
            }

            if (itemBaru == null) {
                keranjang.add(new DataKeranjang(
                    produk.id,
                    produk.nama,
                    produk.harga,
                    jumlahBeli,
                    subtotal
                ));
            }

            tampilKeranjang();
            jumlah.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Masukkan jumlah dalam bentuk angka!");
        }
    }

    // MENAMPILKAN KERANJANG
    void tampilKeranjang() {

        model.setRowCount(0);

        double totalHarga = 0;

        for (DataKeranjang item : keranjang) {
            model.addRow(new Object[]{
                item.nama,
                item.harga,
                item.jumlah,
                item.subtotal
            });

            totalHarga += item.subtotal;
        }

        total.setText("Total: Rp" + totalHarga);
    }

    // THREAD UNTUK MENYIMPAN TRANSAKSI
    void simpanTransaksi() {

        if (keranjang.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Keranjang masih kosong!");
            return;
        }

        // Menyalin data keranjang sebelum masuk background thread.
        ArrayList<DataKeranjang> dataTransaksi =
            new ArrayList<>();

        for (DataKeranjang item : keranjang) {
            dataTransaksi.add(new DataKeranjang(
                item.idProduk,
                item.nama,
                item.harga,
                item.jumlah,
                item.subtotal
            ));
        }

        new SwingWorker<Double, Void>() {

            @Override
            protected Double doInBackground() throws Exception {

                String sqlTransaksi =
                    "INSERT INTO transaksi (id_pengguna, tanggal, total_harga) VALUES (?, NOW(), ?)";

                String sqlDetail =
                    "INSERT INTO detail_transaksi (id_transaksi, id_produk, jumlah, subtotal) VALUES (?, ?, ?, ?)";

                String sqlStok =
                    "UPDATE produk SET stok = stok - ? WHERE id_produk = ? AND stok >= ?";

                double totalHarga = 0;

                for (DataKeranjang item : dataTransaksi) {
                    totalHarga += item.subtotal;
                }

                try (Connection koneksi = Koneksi.getKoneksi()) {

                    koneksi.setAutoCommit(false);

                    try {
                        int idTransaksi;

                        try (PreparedStatement statementTransaksi =
                            koneksi.prepareStatement(
                                sqlTransaksi,
                                Statement.RETURN_GENERATED_KEYS
                            )) {

                            // ID pengguna 1 digunakan sebagai contoh.
                            statementTransaksi.setInt(1, 1);
                            statementTransaksi.setDouble(2, totalHarga);

                            statementTransaksi.executeUpdate();

                            try (ResultSet hasilID =
                                statementTransaksi.getGeneratedKeys()) {

                                if (!hasilID.next()) {
                                    throw new SQLException(
                                        "ID transaksi gagal dibuat!"
                                    );
                                }

                                idTransaksi = hasilID.getInt(1);
                            }
                        }

                        try (PreparedStatement statementDetail =
                                koneksi.prepareStatement(sqlDetail);
                             PreparedStatement statementStok =
                                koneksi.prepareStatement(sqlStok)) {

                            for (DataKeranjang item : dataTransaksi) {

                                statementDetail.setInt(1, idTransaksi);
                                statementDetail.setInt(2, item.idProduk);
                                statementDetail.setInt(3, item.jumlah);
                                statementDetail.setDouble(4, item.subtotal);

                                statementDetail.executeUpdate();

                                statementStok.setInt(1, item.jumlah);
                                statementStok.setInt(2, item.idProduk);
                                statementStok.setInt(3, item.jumlah);

                                int hasilUpdateStok =
                                    statementStok.executeUpdate();

                                if (hasilUpdateStok == 0) {
                                    throw new SQLException(
                                        "Stok produk " + item.nama +
                                        " tidak mencukupi!"
                                    );
                                }
                            }
                        }

                        koneksi.commit();

                    } catch (Exception e) {
                        koneksi.rollback();
                        throw e;
                    }
                }

                return totalHarga;
            }

            @Override
            protected void done() {
                try {
                    double totalHarga = get();

                    JOptionPane.showMessageDialog(
                        halamantransaksi.this,
                        "Transaksi berhasil disimpan!\nTotal: Rp" +
                        totalHarga
                    );

                    keranjang.clear();
                    tampilKeranjang();
                    tampilPilihanProduk();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        halamantransaksi.this,
                        "Transaksi gagal: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new halamantransaksi().setVisible(true);
        });
    }
}
