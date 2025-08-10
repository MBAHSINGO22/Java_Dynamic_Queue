# 📝 Java Dynamic Queue

## Implementasi Queue Dinamis dalam Java

Proyek Java yang menunjukkan implementasi struktur data queue dinamis menggunakan LinkedList untuk operasi antrian.

---

## 📖 Deskripsi Proyek

**Java_Dynamic_Queue** adalah proyek Java yang berfokus pada implementasi queue dinamis menggunakan kelas LinkedList dari Java Collections Framework. Proyek ini mencakup:

- **📊 Queue.java**: Kelas yang mendefinisikan queue dengan metode `enqueue` untuk menambahkan elemen, `dequeue` untuk menghapus elemen depan, `size` untuk mendapatkan ukuran, dan `isEmpty` untuk mengecek kondisi kosong.
- **🔍 MainQueue.java**: Kelas utama yang menguji fungsionalitas queue dengan menambahkan elemen ("A", "B", "C"), menghapus elemen, dan menampilkan ukuran serta status queue.

Proyek ini terdiri dari dua file Java (`MainQueue.java`, `Queue.java`) dalam paket `PERTEMUAN12.QueueDinamis`.🟢

---

## 🧠 Teknologi
- Java

---

## 📂 Struktur File

```
Java_Dynamic_Queue/
├── src/PERTEMUAN12/QueueDinamis/
├── MainQueue.java           # 🔍 Skrip utama untuk pengujian queue
├── Queue.java               # 📊 Implementasi kelas queue
```

---

## 🟢 Catatan:
- Pastikan Anda memiliki Java Development Kit (JDK) yang terinstal.
- Queue menggunakan struktur dinamis berbasis LinkedList, sehingga tidak memiliki batas ukuran tetap.
- Metode `dequeue` mengembalikan `null` jika queue kosong.

---

## 📈 Contoh Output

**MainQueue.java**
```
Enqueue A: true
Enqueue B: true
Enqueue C: true
Ukuran queue: 3
Dequeue: A
Dequeue: B
Ukuran queue setelah dequeue: 1
Apakah queue kosong? false
Dequeue: C
Apakah queue kosong setelah semua elemen di-dequeue? true
```

---

## 👨‍💻 Pengembang
**MBAHSINGO22**  
🔗 [GitHub](https://github.com/MBAHSINGO22)
