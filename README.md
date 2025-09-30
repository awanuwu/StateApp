1. Counter Plus-Minus
   Aplikasi sederhana dengan dua tombol (+ dan –) untuk menambah atau mengurangi angka counter. Nilai counter disimpan dengan `remember { mutableStateOf() }`, dan tidak bisa turun di bawah nol.

2. Kotak Toggle Warna 
   Sebuah `Box` berukuran 200×200 dp yang warnanya bisa berubah setiap kali diklik. Klik pertama jadi merah, klik kedua jadi hijau, lalu bergantian seterusnya. Perubahan warna dikendalikan oleh state boolean (`isRed`).

3. Profil Interaktif 
   Menampilkan foto profil, nama, dan deskripsi singkat. Ada tombol Follow/Unfollow yang bisa ditekan untuk mengubah status. Kalau sudah diikuti, akan muncul teks *“Anda mengikuti akun ini”*, kalau belum diikuti akan muncul *“Anda belum mengikuti akun ini”*.

---

Implementasi State
Di aplikasi ini, state digunakan untuk menyimpan data yang bisa berubah. State dibuat dengan `remember { mutableStateOf(...) }`.  
Kalau state berubah, Compose otomatis memperbarui tampilan yang terkait dengan state itu. Misalnya, saat nilai counter naik, teks *“Counter: …”* langsung ikut berubah tanpa harus dipanggil ulang secara manual.  

Dengan cara ini, tampilan UI selalu sinkron dengan data terbaru.

---

Kenapa Compose lebih simpel dibanding XML?
Kalau pakai XML, biasanya  harus bikin file layout terpisah, lalu hubungkan dengan kode lewat `findViewById()` atau `setText()` secara manual. Di Compose, semua UI ditulis langsung dengan Kotlin dan cukup mendeklarasikan tampilannya. Kalau datanya berubah, tampilan ikut berubah otomatis.  

Hal ini bikin kode jadi lebih bersih, lebih ringkas, dan gampang dipakai ulang. Setiap bagian UI bisa dibuat dalam fungsi `@Composable` sendiri sehingga mudah diatur atau dipindahkan.
