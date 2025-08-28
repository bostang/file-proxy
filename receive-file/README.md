# Backend Dummy File Upload (Spring Boot)

Proyek ini adalah backend sederhana yang dibuat menggunakan Java Spring Boot. Fungsinya adalah untuk menerima file yang diunggah melalui REST API, menyimpannya secara lokal di direktori proyek, dan memberikan respons konfirmasi.

Backend ini digunakan sebagai **endpoint target (Aplikasi A)** untuk menguji fungsionalitas aplikasi proxy (Node.js) yang bertindak sebagai perantara.

## Prasyarat

- Java Development Kit (JDK) 17 atau versi lebih baru
- Apache Maven

## Cara Menjalankan Aplikasi

1. Buka terminal di direktori utama proyek (`/receive-file`).
2. Jalankan perintah berikut:

    ```bash
    ./mvnw spring-boot:run
    ```

    Aplikasi akan berjalan secara default di **port 4000**. Jika port ini sudah digunakan, Anda bisa mengubahnya di file `src/main/resources/application.properties`.

3. Setelah server berjalan, ia akan menunggu file yang diunggah di endpoint `/upload`.

## Endpoint

- **POST `/upload`**
  - Menerima file yang diunggah sebagai `multipart/form-data`.
  - **Field Name:** `file`
  - **Respons Sukses:** `200 OK` dengan pesan `"File 'nama_file.txt' uploaded successfully."`.
  - **Respons Gagal:** `400 Bad Request` atau `500 Internal Server Error` jika terjadi kesalahan.

## Struktur Direktori

File yang diunggah akan disimpan di dalam folder bernama `uploads/` yang akan dibuat secara otomatis di direktori root proyek saat file pertama kali diterima.

```tree
.
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bni/
│   │   │           └── receive\_file/
│   │   │               ├── controller/
│   │   │               │   └── FileUploadController.java
│   │   │               └── ReceiveFileApplication.java
│   │   └── resources/
│   │       └── application.properties
├── pom.xml
└── uploads/             \<-- Folder untuk file yang diunggah

```
