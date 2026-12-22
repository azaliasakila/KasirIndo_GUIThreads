
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class detailtransaksi {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/kasirindo";
        String user = "root";
        String password = "";

        try {
            Connection koneksi = DriverManager.getConnection(
                url, user, password
            );

            Statement statement = koneksi.createStatement();

            String sql = "CREATE TABLE detail_transaksi (" +
                         "id_detail INT AUTO_INCREMENT PRIMARY KEY, " +
                         "id_transaksi INT, " +
                         "id_produk INT, " +
                         "jumlah INT, " +
                         "subtotal DECIMAL(12,2), " +
                         "FOREIGN KEY (id_transaksi) REFERENCES transaksi(id_transaksi), " +
                         "FOREIGN KEY (id_produk) REFERENCES produk(id_produk)" +
                         ")";

            statement.executeUpdate(sql);

            System.out.println("Tabel detail_transaksi berhasil dibuat!");

            koneksi.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
