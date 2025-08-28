# **Dokumentasi API File Proxy**

Aplikasi ini adalah API gateway sederhana yang berfungsi sebagai perantara untuk mengunggah file. Aplikasi ini menerima unggahan file dari sumber eksternal dan secara otomatis meneruskannya ke backend utama.

-----

## **Endpoint**

### `POST /upload`

Mengunggah file ke backend utama.

| Nama Parameter | Lokasi | Tipe | Deskripsi |
| :--- | :--- | :--- | :--- |
| `file` | `body` (`multipart/form-data`) | `file` | File yang akan diunggah. **Ini adalah satu-satunya *field* yang diperlukan.** |

-----

## **Contoh Penggunaan**

### **Menggunakan cURL (dari terminal)**

Gunakan perintah berikut untuk mengirim file dari terminal Anda.

```bash
curl -X POST \
  -F "file=@/path/ke/file_anda/contoh.pdf" \
  http://localhost:3000/upload
```

### **Menggunakan JavaScript (di browser atau Node.js)**

Contoh kode ini menggunakan `fetch` API untuk mengunggah file.

```javascript
const uploadFile = async (file) => {
  const formData = new FormData();
  formData.append('file', file);

  try {
    const response = await fetch('http://localhost:3000/upload', {
      method: 'POST',
      body: formData,
    });
    const result = await response.text();
    console.log(result);
  } catch (error) {
    console.error('Error:', error);
  }
};

// Contoh penggunaan: mengunggah file dari input HTML
const fileInput = document.getElementById('file-input');
fileInput.addEventListener('change', (event) => {
  const file = event.target.files[0];
  if (file) {
    uploadFile(file);
  }
});
```

-----

## **Kode Respon**

| Kode Respon | Deskripsi |
| :--- | :--- |
| `200 OK` | File berhasil diunggah dan diteruskan ke backend utama. |
| `400 Bad Request` | Permintaan tidak valid (misalnya, tidak ada file yang disertakan). |
| `500 Internal Server Error` | Terjadi kesalahan saat meneruskan file (misalnya, backend utama tidak dapat dijangkau). |
