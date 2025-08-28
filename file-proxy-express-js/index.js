const express = require('express');
const multer = require('multer');
const path = require('path');
const axios = require('axios');
require('dotenv').config();
const FormData = require('form-data'); // <-- Tambahkan baris ini

const app = express();
const port = 3000;

// Konfigurasi Multer untuk menyimpan file di memori
const storage = multer.memoryStorage();
const upload = multer({ storage: storage });

// URL API tujuan (Aplikasi A)
const targetApiUrl = process.env.TARGET_API_URL;

// Endpoint untuk menerima file dari Aplikasi B
app.post('/upload', upload.single('file'), async (req, res) => {
  if (!req.file) {
    return res.status(400).send('No file uploaded.');
  }

  const { originalname, buffer } = req.file;

  try {
    // Gunakan pustaka 'form-data'
    const formData = new FormData();
    formData.append('file', buffer, originalname);

    const response = await axios.post(targetApiUrl, formData, {
      headers: formData.getHeaders(), // <-- Gunakan getHeaders() dari pustaka 'form-data'
    });

    // Mengirimkan respons dari Aplikasi A kembali ke Aplikasi B
    res.status(response.status).send(response.data);
  } catch (error) {
    console.error('Error forwarding file:', error.message);
    console.error('Error details:', error.response ? error.response.data : 'No response data');
    res.status(500).send('Failed to forward file.');
  }
});

// Jalankan server
app.listen(port, () => {
  console.log(`File proxy running at http://localhost:${port}`);
  console.log(`Forwarding files to: ${targetApiUrl}`);
});