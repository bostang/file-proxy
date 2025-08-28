# Proyek File Proxy

Proyek ini terdiri dari dua aplikasi yang bekerja sama untuk memfasilitasi pengunggahan file:

1. **Backend Dummy (Spring Boot):** Aplikasi ini berfungsi sebagai server utama yang menerima dan menyimpan file.
2. **File Proxy (Node.js):** Aplikasi ini bertindak sebagai perantara atau gateway yang menerima file dan meneruskannya ke backend Spring Boot.

## Struktur Proyek

Berikut adalah struktur direktori proyek ini:

```bash
.
├── file-proxy-express-js/  # Aplikasi proxy (Node.js)
├── receive-file/           # Aplikasi backend (Spring Boot)
└── README.md
```

## Prasyarat

Sebelum memulai, pastikan Anda telah menginstal semua prasyarat yang diperlukan:

* **Java Development Kit (JDK) 17+**: Diperlukan untuk menjalankan aplikasi Spring Boot.
* **Apache Maven**: Diperlukan untuk mengelola dan menjalankan proyek Spring Boot.
* **Node.js dan npm**: Diperlukan untuk menjalankan aplikasi proxy.

## Panduan Menjalankan Proyek

Untuk menjalankan seluruh sistem, Anda perlu mengaktifkan kedua aplikasi secara bersamaan di terminal yang berbeda.

### Langkah 1: Jalankan Backend Spring Boot

Buka terminal **baru**, lalu masuk ke direktori proyek backend Anda dan jalankan aplikasi:

```bash
cd receive-file/
./mvnw spring-boot:run
```

Tunggu hingga log menunjukkan bahwa aplikasi Spring Boot telah berhasil dimulai dan berjalan di **port 4000**. Biarkan terminal ini tetap terbuka dan berjalan.

### Langkah 2: Jalankan File Proxy Node.js

Buka terminal **lain**, lalu masuk ke direktori proyek proxy Anda:

```bash
cd file-proxy-express-js/
```

Instal dependensi jika ini pertama kalinya Anda menjalankan proyek:

```bash
npm install
```

Pastikan Anda memiliki file `.env` yang mengarah ke backend Spring Boot. Buat file `.env` jika belum ada:

```env
TARGET_API_URL=http://localhost:4000/upload
```

Sekarang, jalankan server proxy:

```bash
node index.js
```

Tunggu hingga log menunjukkan bahwa aplikasi proxy telah berhasil dimulai dan berjalan di **port 3000**. Biarkan terminal ini juga tetap terbuka.

### Langkah 3: Uji Unggahan File

Dengan kedua server yang sudah berjalan, Anda bisa menguji fungsionalitasnya. Buka terminal **ketiga** dan kirim file uji menggunakan cURL:

```bash
curl -X POST -F "file=@./data/text.txt" http://localhost:3000/upload
curl -X POST -F "file=@./data/image.png" http://localhost:3000/upload
```

* Aplikasi proxy (Node.js) di port **3000** akan menerima permintaan ini.
* Proxy kemudian akan meneruskan file ke backend Spring Boot di port **4000**.
* Backend Spring Boot akan memproses dan menyimpan file di folder `uploads/`.
* Anda akan menerima respons `"File 'text.txt' uploaded successfully."` di terminal cURL Anda.

## Pengujian

### Pengujian dengan Postman

![1756376158956](image/README/1756376158956.png)

### Pengujian dengan cURL

![1756376297746](image/README/1756376297746.png)

**tampilan log di Backend**:

![1756376326449](image/README/1756376326449.png)

tampilan file yang sukses terupload:

![1756376377648](image/README/1756376377648.png)
