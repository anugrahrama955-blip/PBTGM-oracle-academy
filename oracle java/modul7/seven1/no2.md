## Identifikasi Bagian-Bagian Kunci Class `Animal`

**Jawaban:** Berikut adalah identifikasi setiap bagian kunci dari class `Animal` sesuai instruksi penandaan (menggunakan simbol/notasi teks agar rapi di file `.md`):

### Legenda Penandaan
| Bagian Kunci | Simbol Penandaan | Keterangan |
| :--- | :--- | :--- |
| **Instance Variable** | `★ ... ★` | Variabel milik objek yang dideklarasikan di level class |
| **Constructor** | `[ ┌── ... ──┐ ]` | Blok konstruktor untuk menginisialisasi objek |
| **Method Signature** | `( ... )` | Nama method beserta daftar tipe parameternya |
| **Parameter** | `▲ ... ▲` | Variabel input yang diterima pada deklarasi method/constructor |
| **Return Type** | `<u>...</u>` | Tipe data nilai kembalian method |

---

### Hasil Identifikasi pada Kode

```java
public class Animal {
 ★int weight, height;★
 ★double speed;★

 [ ┌──────────────────────────────────┐ ]
   Animal() {
       weight = 50;
       height = 4;
       speed = 2; //miles per hour
   }
 [ └────────────────────────────────────┘ ]

 [ ┌──────────────────────────────────┐ ]
   Animal(▲int w▲, ▲int h▲, ▲int s▲) {
       weight = w;
       h = height;
       speed = s
   }
 [ └────────────────────────────────────┘ ]

 public <u>double</u> (getTime(▲double miles▲)) { //mendapatkan jumlah jam untuk menempuh jarak ini
     return miles/speed;
 }

 public <u>int</u> (getWeight()) { return weight; }
 public <u>int</u> (getHeight()) { return height; }
 public <u>double</u> (getSpeed()) { return speed; }
}