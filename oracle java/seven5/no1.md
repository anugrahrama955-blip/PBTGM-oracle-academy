# Perbedaan Abstract Class dan Interface (Java)

| Aspek | Abstract Class | Interface |
| :--- | :--- | :--- |
| **Pewarisan (Inheritance)** | Satu class hanya bisa `extends` satu abstract class (single inheritance). | Satu class bisa `implements` banyak interface (multiple inheritance). |
| **Atribut / State** | Bisa memiliki atribut instance (`int`, `String`, dll.) dengan berbagai access modifier. | Secara default hanya konstanta (`public static final`). |
| **Constructor** | Bisa memiliki constructor (dipanggil saat subclass diinstansiasi). | Tidak memiliki constructor. |
| **Method** | Bisa memiliki abstract method maupun concrete method (dengan implementasi). | Method abstract (`public abstract`), plus `default` dan `static` method. |
| **Access Modifier** | Bisa `public`, `protected`, package-private, atau `private` (pada method konkret/atribut). | Method dan variabel pada dasarnya `public`. |

---

# Kapan Lebih Tepat Menggunakan?

* **Gunakan `abstract class` jika:**
  * Hubungannya bersifat **"is-a"** yang erat dengan dasar/induk bersama (misalnya `Kendaraan` sebagai induk dari `Mobil` dan `Motor`).
  * Ingin berbagi **state (atribut)** dan **implementasi method** umum ke beberapa subclass.
  * Membutuhkan **constructor** atau akses non-publik untuk logika internal.

* **Gunakan `interface` jika:**
  * Mendefinisikan **kontrak kemampuan / perilaku ("can-do")** yang bisa diterapkan pada class yang tidak saling berkerabat (misalnya `DapatTerbang` untuk `Burung` dan `Pesawat`).
  * Membutuhkan **multiple inheritance** tipe/perilaku.
  * Fokus pada *apa* yang harus dilakukan sebuah class, bukan *bagaimana* keadaan internalnya disusun.