
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class produk {

    void tambahProduk(String nama, double harga, int stok) {

        String sql = "INSERT INTO produk (nama_produk, harga, stok) VALUES (?, ?, ?)";

        try {
            Connection koneksi = Koneksi.getKoneksi();

            PreparedStatement statement = koneksi.prepareStatement(sql);

            statement.setString(1, nama);
            statement.setDouble(2, harga);
            statement.setInt(3, stok);

            statement.executeUpdate();

            System.out.println("Produk berhasil ditambahkan!");

            statement.close();
            koneksi.close();

        } catch (Exception e) {
            System.out.println("Gagal menambahkan produk: " + e.getMessage());
        }
    }


void tampilProduk() {

    String sql = "SELECT * FROM produk";

    try {
        Connection koneksi = Koneksi.getKoneksi();

        PreparedStatement statement = koneksi.prepareStatement(sql);

        ResultSet hasil = statement.executeQuery();

        System.out.println("===== DATA PRODUK =====");

        while (hasil.next()) {

            System.out.println("ID Produk    : " + hasil.getInt("id_produk"));
            System.out.println("Nama Produk  : " + hasil.getString("nama_produk"));
            System.out.println("Harga        : " + hasil.getDouble("harga"));
            System.out.println("Stok         : " + hasil.getInt("stok"));

            System.out.println("-----------------------");
        }

        hasil.close();
        statement.close();
        koneksi.close();

    } catch (Exception e) {
        System.out.println("Gagal menampilkan produk: " + e.getMessage());
    }
}
void updateProduk(int id, String nama, double harga, int stok) {
    String sql = "UPDATE produk SET nama_produk = ?, harga = ?, stok = ? WHERE id_produk = ?";

    try {
        Connection koneksi = Koneksi.getKoneksi();
        PreparedStatement statement = koneksi.prepareStatement(sql);

        statement.setString(1, nama);
        statement.setDouble(2, harga);
        statement.setInt(3, stok);
        statement.setInt(4, id);

        int hasil = statement.executeUpdate();

        if (hasil > 0) {
            System.out.println("Produk berhasil diubah!");
        } else {
            System.out.println("Produk tidak ditemukan!");
        }

        statement.close();
        koneksi.close();

    } catch (Exception e) {
        System.out.println("Gagal mengubah produk: " + e.getMessage());
    }
}

void hapusProduk(int id) {
    String sql = "DELETE FROM produk WHERE id_produk = ?";

    try {
        Connection koneksi = Koneksi.getKoneksi();
        PreparedStatement statement = koneksi.prepareStatement(sql);

        statement.setInt(1, id);

        int hasil = statement.executeUpdate();

        if (hasil > 0) {
            System.out.println("Produk berhasil dihapus!");
        } else {
            System.out.println("Produk tidak ditemukan!");
        }

        statement.close();
        koneksi.close();

    } catch (Exception e) {
        System.out.println("Gagal menghapus produk: " + e.getMessage());
    }
}
public static void main(String[] args) {
    produk p = new produk();

    p.hapusProduk(4);
    p.tampilProduk();
}
}
