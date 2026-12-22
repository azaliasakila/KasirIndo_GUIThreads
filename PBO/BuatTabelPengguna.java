
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class BuatTabelPengguna {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/kasirindo";
        String user = "root";
        String password = "";

        try {
            Connection koneksi = DriverManager.getConnection(
                url, user, password
            );

            Statement statement = koneksi.createStatement();

            String sql = "CREATE TABLE pengguna (" +
                         "id_pengguna INT AUTO_INCREMENT PRIMARY KEY, " +
                         "nama VARCHAR(100), " +
                         "username VARCHAR(50), " +
                         "password VARCHAR(255), " +
                         "role VARCHAR(20)" +
                         ")";

            statement.executeUpdate(sql);

            System.out.println("Tabel pengguna berhasil dibuat!");

            koneksi.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
