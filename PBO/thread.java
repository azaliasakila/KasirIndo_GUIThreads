
import java.sql.Connection;

public class thread extends Thread {

    @Override
    public void run() {

        System.out.println("Thread sedang berjalan...");

        try (Connection koneksi = Koneksi.getKoneksi()) {

            if (koneksi != null) {
                System.out.println(
                    "Thread berhasil terhubung ke database Kasirindo!"
                );
            } else {
                System.out.println(
                    "Thread gagal terhubung ke database Kasirindo!"
                );
            }

        } catch (Exception e) {
            System.out.println(
                "Terjadi kesalahan pada Thread: " + e.getMessage()
            );
        }

        System.out.println("Thread selesai dijalankan.");
    }
}
