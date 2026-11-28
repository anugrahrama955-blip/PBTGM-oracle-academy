## 4. Mengapa Dimungkinkan Memiliki Lebih dari Satu Constructor dengan Nama Sama dan Argumen Berbeda?

**Jawaban:** Hal ini bisa dilakukan karena ada fitur **Constructor Overloading** (bagian dari **Method Overloading** di Java). Compiler Java membedakan tiap constructor dari **daftar parameternya** (jumlah, tipe data, dan urutan tipe datanya), bukan cuma dari namanya.

### Kenapa Ini Bisa dan Berguna?
* **Nama Wajib Sama dengan Class:** Constructor di Java harus memakai nama yang sama persis dengan nama class, jadi pembedanya ada pada argumen/parameter saat dipanggil.
* **Compiler Bisa Membedakan:** Selama jumlah, tipe, atau urutan tipe data parameternya berbeda, compiler tahu constructor mana yang dimaksud saat objek dibuat.
* **Lebih Fleksibel Saat Membuat Objek:** Bisa buat objek pakai nilai bawaan (*default*) tanpa argumen, atau langsung mengisi nilai tertentu sesuai kebutuhan.

### Contoh Singkat pada Class `Fish`
```java
public class Fish {
    String typeOfFish;
    int friendliness;

    // Tanpa argumen -> pakai nilai bawaan
    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // Dengan argumen (String, int) -> pakai nilai input
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }
}