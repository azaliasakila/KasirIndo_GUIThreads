
import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {

    public static Connection getKoneksi() {

        String url = "jdbc:mysql://localhost:3306/kasirindo";
        String user = "root";
        String password = "";

        try {
            Connection koneksi = DriverManager.getConnection(
                url, user, password
            );

            return koneksi;

        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
