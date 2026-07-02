# 🚀 API Automation Testing Framework - Invoice Management (QA Challenge)

Framework **Automation API Testing** yang dibangun menggunakan **Katalon Studio (Groovy)** untuk melakukan pengujian terhadap layanan **Backend Invoice API** yang dikembangkan menggunakan **FastAPI (Python)**.

Framework ini tidak hanya melakukan *request* ke API, tetapi juga menerapkan **best practice automation testing**, seperti pemisahan arsitektur, mekanisme *retry*, *soft assertion*, *data-driven testing*, serta menghasilkan laporan pengujian yang bersih dan mudah dipahami.

---

# ✨ Fitur Utama

| Fitur | Deskripsi |
|-------|-----------|
| 🏗️ Clean Architecture | Memisahkan logika menjadi Layer Utils, Layer Flow, dan Test Case agar mudah dikembangkan dan dipelihara. |
| 🛡️ Retry Mechanism | Menangani anomali *random Internal Server Error (500)* dengan mekanisme *custom retry*. |
| 📊 Data-Driven Testing | Menggunakan file CSV untuk menjalankan berbagai skenario positif dan negatif tanpa *hardcode*. |
| 🧺 Soft Assertion | Mengumpulkan seluruh kegagalan validasi dalam satu eksekusi sebelum test dinyatakan gagal. |
| 🧹 Clean HTML Report | Membersihkan *noise* bawaan Katalon menggunakan Test Listener sehingga laporan lebih mudah dibaca. |
| 🌍 Environment Configuration | URL dan kredensial disimpan pada Execution Profile sehingga tidak di-*hardcode*. |

---

# 🛠️ Teknologi yang Digunakan

- Katalon Studio
- Groovy
- REST API Testing
- FastAPI (Backend)
- CSV Data Driven Testing
- HTML Report

---

# 📁 Struktur Project

```text
.
├── Data Files/
│   └── Coverage_Data.csv
│
├── Keywords/
│   ├── flow/
│   │   ├── CoverageFlow.groovy
│   │   ├── InvoiceFlow.groovy
│   │   └── LoginFlow.groovy
│   │
│   └── utils/
│       ├── ApiUtils.groovy
│       └── AssertionUtils.groovy
│
├── Profiles/
│   └── local_env.glbl
│
├── Test Cases/
│   ├── TC_Coverage_DDT
│   └── TC_EndToEnd_Invoice
│
├── Test Listeners/
│   └── ApiTestListener.groovy
│
└── bug_report.txt
```

---

# ⚙️ Prasyarat

Sebelum menjalankan project, pastikan telah tersedia:

- Katalon Studio versi **8.x** atau lebih baru.
- Backend Invoice API telah berjalan.

Contoh URL lokal:

```
http://localhost:8010
```

---

# 🚀 Cara Menjalankan Pengujian

## 1. Clone Repository

```bash
git clone https://github.com/zulfi-alfariz/qa_challenge_api_test.git
```

## 2. Buka Project

Buka **Katalon Studio**, kemudian pilih:

```
File
└── Open Project
```

Pilih folder project yang telah di-*clone*.

---

## 3. Konfigurasi Environment

Masuk ke:

```
Profiles
└── default
```

Pastikan nilai berikut telah sesuai dengan environment yang digunakan:

- baseUrl
- email
- password
- token (opsional)

---

## 4. Menjalankan Test

Buka **Test Suite** yang berisi:

- TC_EndToEnd_Invoice
- TC_Coverage_DDT

Kemudian klik tombol:

```
▶ Run
```

---

## 5. Melihat Hasil Pengujian

Setelah proses selesai, buka:

```
Reports
    └── Latest Execution
```

Laporan dapat diekspor ke format:

- HTML
- PDF

---

# 🧪 Cakupan Pengujian

## ✅ Authentication

- Login
- Pengambilan Bearer Token
- Validasi Invalid Token
- Validasi Wrong Password
- Validasi Format Email Tidak Valid

---

## ✅ End-to-End Validation

- Validasi konsistensi data antara endpoint:

  ```
  GET /invoices
  ```

  dengan

  ```
  GET /invoices/{id}
  ```

- Mendeteksi ketidaksesuaian nilai invoice.
- Memvalidasi format tanggal sesuai standar ISO-8601.

---

## ✅ Business Logic Validation

- Memfilter seluruh invoice dengan status **PENDING**.
- Menghitung ulang nilai **Total Amount**.
- Menangani nilai **NULL** pada nominal invoice.
- Menghitung **Pajak 10%**.
- Memvalidasi endpoint:

```
GET /invoices/unbilled/summary
```

---

## ✅ Negative Testing

Meliputi skenario:

- Invalid Token (401)
- Wrong Password (401)
- Invalid Email (400)
- Empty Payload (400/422)
- Invoice ID Tidak Ditemukan (404)

---

# 📌 Penerapan Best Practice

Framework ini menerapkan beberapa praktik terbaik dalam Automation Testing, antara lain:

- Separation of Concerns
- Controller / Service Object Pattern
- Reusable HTTP Utility
- Custom Retry Mechanism
- Soft Assertion
- Data-Driven Testing (CSV)
- Environment Configuration
- Clean HTML Reporting
- Maintainable Project Structure

---

# 👤 Author

**Zulfi Alfariz**

QA Automation Engineer | SDET

🔗 LinkedIn

https://www.linkedin.com/in/zulfi-alfariz-2462b8210/

---

> Project ini dibuat sebagai bagian dari **QA Automation Challenge Assessment** untuk menunjukkan kemampuan dalam membangun framework Automation API Testing menggunakan Katalon Studio.