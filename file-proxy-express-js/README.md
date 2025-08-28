# File Proxy Service (Node.js)

Proyek ini adalah aplikasi proxy sederhana yang dibangun dengan Node.js dan Express. Aplikasinya berfungsi sebagai perantara **(Aplikasi C)** untuk meneruskan unggahan file dari satu aplikasi **(Aplikasi B)** ke aplikasi backend lainnya **(Aplikasi A)**.

Aplikasi ini mengatasi masalah kompatibilitas library dengan mengunduh file, lalu mengirimkannya ulang ke endpoint tujuan menggunakan library yang berbeda.

## Prasyarat

- Node.js (versi LTS atau terbaru)
- npm (Node Package Manager)

## Cara Menyiapkan dan Menjalankan

1. Instal dependensi yang diperlukan:

    ```bash
    npm install
    ```

2. Buat file `.env` di root direktori proyek. Isi file ini dengan URL API tujuan:

    ```env
    TARGET_API_URL=http://localhost:4000/upload
    ```

    Sesuaikan URL di atas jika backend dummy Anda berjalan di alamat atau port yang berbeda.

3. Jalankan server proxy:

    ```bash
    node index.js
    ```

    Aplikasi akan berjalan di **port 3000** dan siap menerima file.

## Cara Menggunakan

Kirim permintaan `multipart/form-data` dengan field `file` ke endpoint proxy. Anda dapat mengujinya menggunakan cURL:

```bash
curl -X POST -F "file=@./path/to/your/file.txt" http://localhost:3000/upload
````

Setelah menerima permintaan, server proxy akan secara otomatis meneruskan file tersebut ke `TARGET_API_URL` yang dikonfigurasi.

## Teknologi

- **Node.js**: Lingkungan runtime JavaScript.
- **Express**: Framework web minimalis dan fleksibel untuk Node.js.
- **Multer**: Middleware untuk menangani `multipart/form-data`.
- **axios**: Klien HTTP berbasis janji (Promise) untuk Node.js.
- **form-data**: Pustaka untuk membuat objek `multipart/form-data` yang dapat diunggah.
- **dotenv**: Memuat variabel lingkungan dari file `.env`.
