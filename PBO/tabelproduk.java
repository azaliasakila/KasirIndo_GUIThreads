
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class tabelproduk {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/kasirindo";
        String user = "root";
        String password = "";

        try {
            Connection koneksi = DriverManager.getConnection(
                url, user, password
            );

            Statement statement = koneksi.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS produk (" +
                         "id_produk INT AUTO_INCREMENT PRIMARY KEY, " +
                         "nama_produk VARCHAR(100), " +
                         "harga DECIMAL(12,2), " +
                         "stok INT" +
                         ")";

            statement.executeUpdate(sql);

            System.out.println("Tabel produk berhasil dibuat!");

            koneksi.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
