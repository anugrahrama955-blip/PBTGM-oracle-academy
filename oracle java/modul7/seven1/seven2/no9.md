## 9. Hasil Uji `nicestFish()` dengan Ikan pada Soal Nomor 6

**Jawaban:** Ikan yang dikembalikan adalah **Ikan 1 (Amber — `AngelFish`, tingkat keramahan `5`)**, karena tingkat keramahannya (`5` / sangat ramah) lebih tinggi dibandingkan **Ikan 2 (James — `Guppy`, tingkat keramahan `3` / netral)**.

### Perbandingan Data Ikan (Soal Nomor 6)
| Ikan | Nama | Jenis (`typeOfFish`) | Tingkat Keramahan (`friendliness`) | Keterangan |
| :--- | :--- | :--- | :--- | :--- |
| **Ikan 1** | Amber | `AngelFish` | `5` | Sangat ramah (tertinggi → dikembalikan) |
| **Ikan 2** | James | `Guppy` | `3` | Netral |

### Contoh Kode Pengujian
```java
public class FishMain {
    public static Fish nicestFish(Fish... fishes) {
        if (fishes == null || fishes.length == 0) {
            return null;
        }

        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }

    public static void main(String[] args) {
        String namaIkan1 = "Amber";
        Fish ikan1 = new Fish("AngelFish", 5);

        String namaIkan2 = "James";
        Fish ikan2 = new Fish("Guppy", 3);

        Fish hasil = nicestFish(ikan1, ikan2);
        System.out.println("Ikan paling ramah: " + hasil.typeOfFish + " (Friendliness: " + hasil.getFriendliness() + ")");
    }
}