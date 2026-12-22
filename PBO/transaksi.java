
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class transaksi {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/kasirindo";
        String user = "root";
        String password = "";

        try {
            Connection koneksi = DriverManager.getConnection(
                url, user, password
            );

            Statement statement = koneksi.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS transaksi (" +
                         "id_transaksi INT AUTO_INCREMENT PRIMARY KEY, " +
                         "id_pengguna INT, " +
                         "tanggal DATETIME, " +
                         "total_harga DECIMAL(12,2), " +
                         "FOREIGN KEY (id_pengguna) REFERENCES pengguna(id_pengguna)" +
                         ")";

            statement.executeUpdate(sql);

            System.out.println("Tabel transaksi berhasil dibuat!");

            koneksi.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
