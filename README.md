Nama: Lutfi Khoifafatuzahro

NIM: 25183207042

cara menjalankan program:
Cara Menjalankan
Menggunakan Apache NetBeans
Persyaratan: Apache NetBeans IDE dan JDK (Java Development Kit) sudah terpasang. 
1. Unduh repository ini (Code > Download ZIP) lalu ekstrak, atau lakukan git clone.
Buka Apache NetBeans.
2. Pilih menu File > Open Project...
3. Pilih folder project Mainclass_13 (folder yang memiliki ikon project NetBeans), lalu klik Open Project.
4. Pada panel Projects di sisi kiri, pastikan project Mainclass_13 muncul. Buka Source Packages > mainclass_13 untuk melihat file Kendaraan.java, Mobil.java, Motor.java, dan Mainclass_13.java.
5. Klik kanan project Mainclass_13, lalu pilih Run (atau tekan F6).
7. Hasil program tampil pada jendela Output di bagian bawah NetBeans.

Jika NetBeans menanyakan main class, pilih mainclass_13.Mainclass_13. Alternatif lain: buka file Mainclass_13.java, klik kanan di dalam editor, lalu pilih Run File (atau tekan Shift + F6).

screenshot output:
<img width="341" height="162" alt="Screenshot 2026-12-16 200341" src="https://github.com/user-attachments/assets/f02179c2-41aa-4c8d-9145-7c4531189e4c" />


1. Mengapa class Kendaraan dibuat abstract? Apa yang terjadi jika Anda menulis new 
Kendaraan(...)?

jawaban:Class  Kendaraan  dibuat abstract karena kendaraan merupakan konsep umum, dan belum ada isi aturan pasti untuk menghitung biaya sewa. Setiap subclass yaitu Mobil  dan  Motor  memiliki cara perhitungan biaya yang berbeda, sehingga mereka wajib mengimplementasikan method hitungBiayaSewa() dengan isi aturan masing‑masing subclas.Jika menulis  new Kendaraan(...) , program akan gagal dikompilasi dan muncul pesan "error:Kendaraan is abstract; cannot be instantiated" <img width="4080" height="865" alt="IMG_20261213_090831" src="https://github.com/user-attachments/assets/b2ae3e9c-a375-47bf-913a-19710f65198a" /> Karena class abstract tidak boleh dibuat objeknya secara langsung pada clas manapun baik itu class parent, child, ataupun mainclasnya
 

2. Apa keuntungan menyimpan Mobil dan Motor dalam satu list bertipe Kendaraan?
   
jawaban: Keuntungan dari konsep polymorphism (method-nya sama, tapi isi / perilakunya beda, tergantung objek yang memanggilnya). Semua objek Mobil  dan  Motor  bisa disimpan dalam satu list bertipe Kendaraan , lalu diproses menggunakan satu perulangan. Saat memanggil method hitungBiayaSewa(), Java secara otomatis memilih method milik isi atau objek aslinya pada clas child. Selain itu, program menjadi lebih mudah dikembangkan. Jika nanti ingin menatambah jenis kendaraan baru seperti  Bus , kode di class utama tidak perlu banyak diubah.
