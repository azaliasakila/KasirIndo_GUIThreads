<div align="center">

# 🛒 KASIRINDO
### Aplikasi Kasir Berbasis Java Swing & MySQL

<p>
  <img src="https://img.shields.io/badge/Java-JDK%2011%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/GUI-Java%20Swing-1676A3?style=for-the-badge&logo=java&logoColor=white" alt="Java Swing">
  <img src="https://img.shields.io/badge/Database-MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Connection-JDBC-6B7280?style=for-the-badge" alt="JDBC">
  <img src="https://img.shields.io/badge/Concurrency-Thread%20%26%20SwingWorker-2E8B57?style=for-the-badge" alt="Multithreading">
</p>

**Kasirindo** merupakan aplikasi kasir desktop sederhana untuk mengelola data produk dan transaksi penjualan. Aplikasi dibuat menggunakan Java Swing sebagai antarmuka, MySQL sebagai penyimpanan data, serta JDBC sebagai penghubung antara aplikasi dan database.

Proyek ini juga menerapkan konsep **Multithreading** menggunakan `Thread` dan `SwingWorker` agar proses database dapat dijalankan di latar belakang sehingga GUI tetap responsif.

<br>

| 📦 Kelola Produk | 🧾 Transaksi | 🗄️ MySQL | 🧵 Multithreading |
|:---:|:---:|:---:|:---:|
| Tambah, ubah, hapus | Keranjang & total | Penyimpanan data | Background process |

<br>

[📖 Tentang Proyek](#-tentang-proyek) ·
[✨ Fitur](#-fitur-utama) ·
[🧠 Konsep](#-konsep-pemrograman-yang-diterapkan) ·
[🔄 Thread](#-penerapan-multithreading) ·
[📁 Struktur](#-struktur-proyek) ·
[🗄️ Database](#️-database) ·
[🚀 Instalasi](#-cara-menjalankan)

</div>

---

## 👩‍💻 Identitas Pengembang

| Keterangan | Identitas |
|:--|:--|
| **Nama** | Azalia Sakila |
| **NIM** | F1D02510005 |
| **Kelas** | 3B |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (PBO) |

---

## 📖 Tentang Proyek

Kasirindo dikembangkan sebagai proyek pembelajaran **Pemrograman Berorientasi Objek (PBO)**. Aplikasi ini menyediakan fitur dasar kasir melalui antarmuka grafis (*Graphical User Interface* / GUI).

Pengguna dapat melihat dan mengelola daftar produk, memasukkan produk ke keranjang transaksi, menghitung total pembelian, menyimpan transaksi, serta memperbarui stok produk secara otomatis setelah transaksi berhasil.

### Tujuan pengembangan

1. Menerapkan pemrograman Java berbasis objek.
2. Membuat antarmuka desktop menggunakan Java Swing.
3. Menghubungkan aplikasi Java dengan database MySQL melalui JDBC.
4. Mengimplementasikan operasi CRUD (*Create, Read, Update, Delete*).
5. Menerapkan multithreading agar proses database tidak menghambat respons GUI.

---

## ✨ Fitur Utama

<table>
<tr>
<td width="50%" valign="top">

### 📦 1. Pengelolaan Produk

- Menampilkan daftar produk dari database.
- Menambahkan produk baru.
- Mengubah nama produk, harga, dan stok.
- Menghapus produk yang dipilih.
- Menampilkan data dalam `JTable`.
- Memuat ulang tabel setelah perubahan data.

</td>
<td width="50%" valign="top">

### 🧾 2. Transaksi Penjualan

- Mengambil pilihan produk dari database.
- Memasukkan jumlah produk yang dibeli.
- Menambahkan produk ke keranjang.
- Memeriksa ketersediaan stok.
- Menghitung subtotal setiap produk.
- Menghitung total harga transaksi.
- Menyimpan transaksi dan detail transaksi.
- Mengurangi stok produk setelah transaksi berhasil.

</td>
</tr>
<tr>
<td width="50%" valign="top">

### 🗄️ 3. Integrasi Database

- Menggunakan MySQL sebagai database.
- Menggunakan JDBC untuk koneksi Java dan MySQL.
- Menggunakan `PreparedStatement` untuk menjalankan query.
- Mengelola data produk, pengguna, transaksi, dan detail transaksi.
- Menggunakan relasi *foreign key* antartabel.

</td>
<td width="50%" valign="top">

### 🧵 4. Multithreading

- Menggunakan class `Thread` untuk pengecekan koneksi database.
- Menggunakan `SwingWorker` untuk menjalankan operasi database di background.
- Memisahkan proses database dari pembaruan tampilan GUI.
- Menggunakan `doInBackground()` untuk proses di latar belakang.
- Menggunakan `done()` untuk memperbarui GUI setelah proses selesai.

</td>
</tr>
</table>


---

## 🖼️ Tampilan Aplikasi

<table>
  <tr>
    <td width="50%" align="center" valign="top">
      <strong>Halaman Utama</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 220831.png" alt="Halaman utama Kasirindo" width="100%">
    </td>
    <td width="50%" align="center" valign="top">
      <strong>Daftar Produk</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221014.png" alt="Daftar produk Kasirindo" width="100%">
    </td>
  </tr>
  <tr>
    <td width="50%" align="center" valign="top">
      <strong>Form Tambah Produk</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221212.png" alt="Form tambah produk" width="100%">
    </td>
    <td width="50%" align="center" valign="top">
      <strong>Produk Berhasil Ditambahkan</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221222.png" alt="Produk berhasil ditambahkan" width="100%">
    </td>
  </tr>
  <tr>
    <td width="50%" align="center" valign="top">
      <strong>Form Ubah Produk</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221501.png" alt="Form ubah produk" width="100%">
    </td>
    <td width="50%" align="center" valign="top">
      <strong>Produk Berhasil Diubah</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221510.png" alt="Produk berhasil diubah" width="100%">
    </td>
  </tr>
  <tr>
    <td width="50%" align="center" valign="top">
      <strong>Konfirmasi Hapus Produk</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221524.png" alt="Konfirmasi hapus produk" width="100%">
    </td>
    <td width="50%" align="center" valign="top">
      <strong>Produk Berhasil Dihapus</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221533.png" alt="Produk berhasil dihapus" width="100%">
    </td>
  </tr>
  <tr>
    <td width="50%" align="center" valign="top">
      <strong>Halaman Transaksi dan Keranjang</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221329.png" alt="Halaman transaksi dan keranjang" width="100%">
    </td>
    <td width="50%" align="center" valign="top">
      <strong>Transaksi Berhasil Disimpan</strong><br>
      <img src="GUIPBOsc/Screenshot 2026-12-22 221402.png" alt="Transaksi berhasil disimpan" width="100%">
    </td>
  </tr>
</table>

---

## 🧠 Konsep Pemrograman yang Diterapkan

| Konsep | Implementasi pada Kasirindo |
|:--|:--|
| **Object-Oriented Programming** | Menggunakan class terpisah untuk koneksi, menu, produk, dan transaksi. |
| **Java Swing** | Membuat GUI menggunakan `JFrame`, `JPanel`, `JLabel`, `JButton`, `JTable`, `JTextField`, dan `JComboBox`. |
| **Event Listener** | Menangani klik tombol melalui `addActionListener()`. |
| **JDBC** | Menghubungkan aplikasi Java dengan MySQL menggunakan `Connection`, `PreparedStatement`, dan `ResultSet`. |
| **CRUD** | Menambah, menampilkan, mengubah, dan menghapus data produk. |
| **Multithreading** | Menjalankan pekerjaan tertentu melalui `Thread` dan `SwingWorker`. |
| **Exception Handling** | Menangani kesalahan menggunakan `try-catch`. |
| **Database Transaction** | Menggunakan `setAutoCommit(false)`, `commit()`, dan `rollback()` pada proses penyimpanan transaksi. |

---

## 🔄 Penerapan Multithreading

Multithreading merupakan mekanisme yang memungkinkan program menjalankan beberapa alur pekerjaan. Pada aplikasi GUI, proses database yang membutuhkan waktu sebaiknya tidak dijalankan langsung pada *Event Dispatch Thread* (EDT), karena dapat membuat tampilan tidak merespons.

Kasirindo menggunakan dua pendekatan multithreading:

### 1. Class `Thread`

Class `thread.java` mewarisi class `Thread` dan menjalankan pengecekan koneksi database melalui method `run()`.

```java
public class thread extends Thread {

    @Override
    public void run() {
        try {
            Connection koneksi = Koneksi.getKoneksi();

            System.out.println(
                "Thread berhasil terhubung ke database Kasirindo!"
            );

            koneksi.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Thread dijalankan menggunakan:

```java
new thread().start();
```

Keterangan:
- `extends Thread` — menjadikan class sebagai turunan dari class `Thread`.
- `run()` — berisi pekerjaan yang akan dijalankan.
- `start()` — memulai thread baru sehingga method `run()` dijalankan pada alur terpisah.

### 2. `SwingWorker`

`SwingWorker` digunakan untuk menjalankan pekerjaan yang membutuhkan waktu di background pada aplikasi Java Swing.

Contoh pola penggunaannya:

```java
new SwingWorker<Void, Void>() {

    @Override
    protected Void doInBackground() throws Exception {
        // Proses database dijalankan di background
        return null;
    }

    @Override
    protected void done() {
        // Memperbarui GUI setelah proses selesai
    }

}.execute();
```

Keterangan:

| Method | Fungsi |
|:--|:--|
| `doInBackground()` | Menjalankan proses database di background thread. |
| `done()` | Menangani hasil proses dan memperbarui GUI pada EDT. |
| `execute()` | Memulai pekerjaan `SwingWorker`. |

### 3. Penerapan pada Kasirindo

| Bagian aplikasi | Proses yang dijalankan |
|:--|:--|
| `thread.java` | Pengecekan koneksi database menggunakan `Thread`. |
| `HalamanProduk.java` | Menampilkan data produk menggunakan `SwingWorker`. |
| `HalamanProduk.java` | Menambah, mengubah, dan menghapus produk menggunakan `SwingWorker`. |
| `halamantransaksi.java` | Mengambil pilihan produk menggunakan `SwingWorker`. |
| `halamantransaksi.java` | Menyimpan transaksi, detail transaksi, dan memperbarui stok menggunakan `SwingWorker`. |
| `MenuUtama.java` | Memulai pengecekan koneksi ketika aplikasi dijalankan. |

### 4. Alur kerja multithreading

```mermaid
flowchart TD
    A["Menu Utama / GUI"] --> B["Pengguna memilih fitur"]
    B --> C["SwingWorker.execute()"]
    C --> D["doInBackground()"]
    D --> E[("Database MySQL")]
    E --> F["Hasil proses database"]
    F --> G["done() pada EDT"]
    G --> H["GUI diperbarui"]
    A --> I["thread.start()"]
    I --> J["thread.run()"]
    J --> E
```

**Manfaat penerapan multithreading:**
- Mengurangi risiko GUI mengalami *freezing* saat menunggu proses database.
- Memisahkan pekerjaan database dari pembaruan tampilan.
- Menjaga aplikasi tetap responsif ketika operasi database sedang berlangsung.

---

## 📁 Struktur Proyek

```text
Kasirindo/
│
├── lib/
│   └── mysql-connector-j.jar     # Driver JDBC MySQL
│
├── Koneksi.java                 # Pengaturan koneksi database
├── main.java                    # File utama / entry point awal
├── MenuUtama.java               # Tampilan menu utama aplikasi
│
├── HalamanProduk.java            # GUI pengelolaan produk
├── halamantransaksi.java         # GUI transaksi penjualan
│
├── thread.java                   # Implementasi class Thread
│
├── produk.java                   # Operasi data produk
├── tabelproduk.java              # Pembuatan tabel produk
├── transaksi.java                # Pembuatan tabel transaksi
├── detailtransaksi.java          # Pembuatan tabel detail transaksi
├── BuatTabelPengguna.java        # Pembuatan tabel pengguna
│
└── README.md                     # Dokumentasi proyek
```

> Nama file dan class pada proyek mengikuti penamaan yang digunakan dalam kode Java. Perhatikan huruf besar dan kecil ketika menjalankan class melalui terminal.

---

## 🗄️ Database

Aplikasi menggunakan database MySQL dengan nama **`kasirindo`**.

### Tabel yang digunakan

| Tabel | Fungsi |
|:--|:--|
| `pengguna` | Menyimpan data pengguna aplikasi. |
| `produk` | Menyimpan data produk, harga, dan stok. |
| `transaksi` | Menyimpan data utama transaksi penjualan. |
| `detail_transaksi` | Menyimpan rincian produk pada setiap transaksi. |

### Relasi antartabel

```mermaid
erDiagram
    PENGGUNA ||--o{ TRANSAKSI : melakukan
    TRANSAKSI ||--o{ DETAIL_TRANSAKSI : memiliki
    PRODUK ||--o{ DETAIL_TRANSAKSI : tercatat

    PENGGUNA {
        int id_pengguna PK
        varchar nama
        varchar username
        varchar password
        varchar role
    }

    PRODUK {
        int id_produk PK
        varchar nama_produk
        decimal harga
        int stok
    }

    TRANSAKSI {
        int id_transaksi PK
        int id_pengguna FK
        datetime tanggal
        decimal total_harga
    }

    DETAIL_TRANSAKSI {
        int id_detail PK
        int id_transaksi FK
        int id_produk FK
        int jumlah
        decimal subtotal
    }
```

### Konfigurasi koneksi

Pengaturan koneksi database berada pada file `Koneksi.java`.

Konfigurasi lokal yang digunakan:

| Parameter | Nilai |
|:--|:--|
| **Host** | `localhost` |
| **Port** | `3306` |
| **Database** | `kasirindo` |
| **Username** | `root` |
| **Password** | Kosong (`""`), jika menggunakan konfigurasi default XAMPP |

### SQL dasar database

Jika database belum tersedia, buat melalui phpMyAdmin atau jalankan:

```sql
CREATE DATABASE kasirindo;
```

Setelah itu, pilih database `kasirindo` dan buat tabel sesuai struktur yang digunakan oleh file pembuat tabel pada proyek.

**Catatan:** Jalankan pembuatan tabel dengan memperhatikan urutan relasi: `pengguna` dan `produk` terlebih dahulu, kemudian `transaksi`, lalu `detail_transaksi`. Tabel `produk` harus memiliki kolom `id_produk`, `nama_produk`, `harga`, dan `stok` sesuai query pada aplikasi.

---

## 🚀 Cara Menjalankan

### 1. Persyaratan

Pastikan perangkat sudah memiliki:

- **JDK** — disarankan JDK 11 atau lebih baru.
- **Visual Studio Code** — sebagai editor kode.
- **XAMPP** — untuk menjalankan MySQL dan phpMyAdmin.
- **MySQL Connector/J** — driver JDBC MySQL.
- **Java Extension Pack** — ekstensi Java pada VS Code.

### 2. Menyiapkan database melalui XAMPP

1. Buka **XAMPP Control Panel**.
2. Aktifkan **Apache** dan **MySQL**.
3. Buka phpMyAdmin melalui `http://localhost/phpmyadmin`.
4. Buat database dengan nama `kasirindo`.
5. Buat tabel `pengguna`, `produk`, `transaksi`, dan `detail_transaksi` sesuai struktur proyek.
6. Pastikan konfigurasi `Koneksi.java` mengarah ke database `kasirindo`.

### 3. Memasang MySQL Connector/J

Pastikan file MySQL Connector/J berada di folder `lib/`.

Contoh:

```text
Kasirindo/
└── lib/
    └── mysql-connector-j.jar
```

Nama file `.jar` dapat berbeda sesuai versi driver yang diunduh.

### 4. Compile dan jalankan melalui terminal VS Code

Buka terminal pada folder utama proyek.

**Kompilasi seluruh file Java:**

```powershell
javac -cp ".;lib/*" *.java
```

**Jalankan aplikasi:**

```powershell
java -cp ".;lib/*" MenuUtama
```

Jika class utama yang digunakan masih `main`, jalankan sesuai nama class tersebut dan pastikan method `main()` tersedia.

---

## 🧾 Alur Penggunaan Aplikasi

| Tahap | Aktivitas |
|:--:|:--|
| **01** | Jalankan aplikasi Kasirindo. |
| **02** | Pilih menu **Kelola Produk** untuk melihat data produk. |
| **03** | Tambahkan, ubah, atau hapus produk sesuai kebutuhan. |
| **04** | Buka menu **Transaksi**. |
| **05** | Pilih produk dan masukkan jumlah pembelian. |
| **06** | Tambahkan produk ke keranjang dan periksa total harga. |
| **07** | Klik **Simpan Transaksi** untuk menyimpan transaksi. |
| **08** | Sistem menyimpan transaksi, detail transaksi, dan memperbarui stok produk. |

---

## 🛠️ Troubleshooting

| Kendala | Hal yang perlu diperiksa |
|:--|:--|
| `No suitable driver found` | Pastikan MySQL Connector/J tersedia di folder `lib/` dan classpath sudah menyertakan `lib/*`. |
| `Communications link failure` | Pastikan MySQL pada XAMPP aktif dan port koneksi benar. |
| `Unknown database 'kasirindo'` | Pastikan database `kasirindo` sudah dibuat. |
| `Table doesn't exist` | Pastikan seluruh tabel yang diperlukan sudah dibuat. |
| `Cannot add or update a child row` | Pastikan ID pada tabel induk tersedia sebelum menyimpan data yang memiliki foreign key. |
| Data produk tidak tampil | Periksa koneksi, nama tabel, dan nama kolom pada database. |
| Class tidak ditemukan | Periksa nama class utama dan perintah `java` yang digunakan. |

---

## 🚀 Pengembangan Selanjutnya

Fitur yang dapat ditambahkan untuk pengembangan Kasirindo:

- Login dan logout pengguna.
- Hak akses berdasarkan role pengguna.
- Riwayat transaksi.
- Cetak struk pembayaran.
- Pencarian dan filter produk.
- Laporan penjualan harian dan bulanan.
- Validasi input yang lebih lengkap.
- Indikator *loading* ketika proses database berlangsung.

---

<div align="center">

## 🛒 KASIRINDO

**Simple Cashier Application · Efficient Transaction · Responsive Interface**

<br>

Dikembangkan sebagai proyek pembelajaran  
**Pemrograman Berorientasi Objek (PBO)**

<br>

<sub>Java Swing ☕ · JDBC · MySQL · Multithreading</sub>

</div>
