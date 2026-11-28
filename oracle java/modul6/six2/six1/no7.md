## 7. Simulasi Permainan Kartu *Blackjack* (`Card`, `Deck`, `Hand`, dan `Main`)

Program ini mengimplementasikan seluruh fitur dari poin **a** hingga **d**: pengacakan dek kartu (`shuffle`), pengelolaan tangan pemain maksimal 5 kartu (`Hand`), penyesuaian nilai kartu *Ace* otomatis dari `11` menjadi `1` jika total poin melebihi `21`, serta giliran *Dealer* yang berhenti mengambil kartu saat poin mencapai `16` atau lebih.

### 1. `Card.java`
Menyimpan atribut `suit`, `name`, dan `points`, dengan nilai awal `"Ace"` diatur menjadi `11`.

```java
public class Card {
    String suit, name;
    int points;

    public Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(name);
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }

    public String getName(int i) {
        switch (i) {
            case 1:  return "Ace";
            case 2:  return "Two";
            case 3:  return "Three";
            case 4:  return "Four";
            case 5:  return "Five";
            case 6:  return "Six";
            case 7:  return "Seven";
            case 8:  return "Eight";
            case 9:  return "Nine";
            case 10: return "Ten";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return "Unknown";
        }
    }

    public int getPoints(String n) {
        switch (n) {
            case "Ace":   return 11; // Ace dihitung 11 di awal
            case "Two":   return 2;
            case "Three": return 3;
            case "Four":  return 4;
            case "Five":  return 5;
            case "Six":   return 6;
            case "Seven": return 7;
            case "Eight": return 8;
            case "Nine":  return 9;
            case "Ten":
            case "Jack":
            case "Queen":
            case "King":  return 10;
            default:      return 0;
        }
    }

    public String getSuit(int i) {
        switch (i) {
            case 1:  return "Diamonds";
            case 2:  return "Clubs";
            case 3:  return "Spades";
            case 4:  return "Hearts";
            default: return "Unknown";
        }
    }
}
```

---

### 2. `Deck.java`
Menambahkan *method* `shuffle()` untuk mengacak urutan 52 kartu dan `dealCard()` untuk membagikan kartu dari urutan teratas dek.

```java
public class Deck {
    Card[] cardArray = new Card[52];
    int nextCardIndex = 0;

    public Deck() {
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;
        for (int i = 1; i <= suits; i++) {
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    // Fitur a: Mengacak posisi seluruh kartu di dalam deck
    public void shuffle() {
        for (int i = 0; i < cardArray.length; i++) {
            int randomIndex = (int) (Math.random() * cardArray.length);
            Card temp = cardArray[i];
            cardArray[i] = cardArray[randomIndex];
            cardArray[randomIndex] = temp;
        }
        nextCardIndex = 0;
    }

    // Membagikan satu kartu teratas dari deck
    public Card dealCard() {
        if (nextCardIndex < cardArray.length) {
            return cardArray[nextCardIndex++];
        }
        return null;
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++) {
            System.out.println(cardArray[i]);
        }
    }
}
```

---

### 3. `Hand.java`
Menampung maksimal 5 referensi objek `Card`, menghitung total poin, dan otomatis mengubah nilai `"Ace"` dari `11` menjadi `1` apabila total poin melebihi `21`.

```java
public class Hand {
    Card[] cards = new Card[5];
    int cardCount = 0;

    // Menambahkan kartu ke tangan (maksimal 5 kartu)
    public void addCard(Card c) {
        if (cardCount < cards.length && c != null) {
            cards[cardCount] = c;
            cardCount++;
            adjustForAce();
        }
    }

    // Fitur c: Jika total poin > 21, cari Ace bernilai 11 dan ubah menjadi 1
    public void adjustForAce() {
        while (getPoints() > 21) {
            boolean aceAdjusted = false;
            for (int i = 0; i < cardCount; i++) {
                if (cards[i].name.equals("Ace") && cards[i].points == 11) {
                    cards[i].points = 1;
                    aceAdjusted = true;
                    break;
                }
            }
            // Hentikan loop jika sudah tidak ada lagi Ace bernilai 11
            if (!aceAdjusted) {
                break;
            }
        }
    }

    // Menghitung total poin seluruh kartu di tangan
    public int getPoints() {
        int total = 0;
        for (int i = 0; i < cardCount; i++) {
            total += cards[i].points;
        }
        return total;
    }

    public boolean isFull() {
        return cardCount >= cards.length;
    }

    public void printHand() {
        for (int i = 0; i < cardCount; i++) {
            System.out.println("- " + cards[i] + " (" + cards[i].points + " poin)");
        }
    }
}
```

---

### 4. `Main.java`
Menguji pengacakan dek, mengatur giliran pemain, menjalankan giliran *Dealer* (berhenti di poin `>= 16`), dan menentukan pemenang.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Fitur a: Membuat deck, mengacaknya, dan memverifikasi hasil acakan
        Deck d = new Deck();
        d.shuffle();
        System.out.println("=== ISI DECK SETELAH DIACAK ===");
        d.print();

        // Fitur b & d: Menyiapkan Hand untuk Pemain dan Dealer
        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        // Membagikan 2 kartu awal masing-masing ke Pemain dan Dealer
        playerHand.addCard(d.dealCard());
        playerHand.addCard(d.dealCard());
        dealerHand.addCard(d.dealCard());
        dealerHand.addCard(d.dealCard());

        System.out.println("\n===============================");
        System.out.println("   PERMAINAN KARTU (21)");
        System.out.println("===============================");

        // Giliran Pemain
        while (playerHand.getPoints() <= 21 && !playerHand.isFull()) {
            System.out.println("\nKartu Anda saat ini:");
            playerHand.printHand();
            System.out.println("Total poin Anda: " + playerHand.getPoints());

            if (playerHand.getPoints() == 21) {
                System.out.println("Anda mencapai 21 poin!");
                break;
            }

            System.out.print("Apakah Anda ingin mengambil kartu lagi? (y/n): ");
            char pilihan = Character.toLowerCase(input.next().charAt(0));

            if (pilihan == 'y') {
                Card kartuBaru = d.dealCard();
                System.out.println("Anda mendapatkan: " + kartuBaru);
                playerHand.addCard(kartuBaru);
            } else {
                break;
            }
        }

        // Menampilkan kondisi akhir tangan Pemain
        System.out.println("\n--- Hasil Akhir Pemain ---");
        playerHand.printHand();
        int playerPoints = playerHand.getPoints();
        System.out.println("Total Poin Pemain: " + playerPoints);

        // Cek apakah pemain melebihi 21 (Bust)
        if (playerPoints > 21) {
            System.out.println("\nPoin Anda melebihi 21! Dealer menang.");
        } else {
            // Fitur d: Giliran Dealer (berhenti jika poin 16 atau lebih, atau kartu penuh 5)
            System.out.println("\n--- Giliran Dealer ---");
            while (dealerHand.getPoints() < 16 && !dealerHand.isFull()) {
                Card kartuDealer = d.dealCard();
                System.out.println("Dealer mengambil: " + kartuDealer);
                dealerHand.addCard(kartuDealer);
            }

            System.out.println("\nKartu Akhir Dealer:");
            dealerHand.printHand();
            int dealerPoints = dealerHand.getPoints();
            System.out.println("Total Poin Dealer: " + dealerPoints);

            // Menentukan Pemenang
            System.out.println("\n=== HASIL PERTANDINGAN ===");
            if (dealerPoints > 21) {
                System.out.println("Dealer melebihi 21! Selamat, Anda MENANG!");
            } else if (playerPoints > dealerPoints) {
                System.out.println("Selamat, Anda MENANG dengan " + playerPoints + " poin melawan " + dealerPoints + " poin!");
            } else if (dealerPoints > playerPoints) {
                System.out.println("Dealer MENANG dengan " + dealerPoints + " poin melawan " + playerPoints + " poin.");
            } else {
                System.out.println("Permainan SERI (Tie) pada " + playerPoints + " poin!");
            }
        }

        input.close();
    }
}
```

### Contoh *Output* Program

```text
=== ISI DECK SETELAH DIACAK ===
The Seven of Hearts
The Ace of Spades
The Nine of Clubs
... (49 kartu acak lainnya)

===============================
   PERMAINAN KARTU (21)
===============================

Kartu Anda saat ini:
- The Seven of Hearts (7 poin)
- The Nine of Clubs (9 poin)
Total poin Anda: 16
Apakah Anda ingin mengambil kartu lagi? (y/n): y
Anda mendapatkan: The Ace of Diamonds

Kartu Anda saat ini:
- The Seven of Hearts (7 poin)
- The Nine of Clubs (9 poin)
- The Ace of Diamonds (1 poin)
Total poin Anda: 17
Apakah Anda ingin mengambil kartu lagi? (y/n): n

--- Hasil Akhir Pemain ---
- The Seven of Hearts (7 poin)
- The Nine of Clubs (9 poin)
- The Ace of Diamonds (1 poin)
Total Poin Pemain: 17

--- Giliran Dealer ---
Dealer mengambil: The Four of Clubs

Kartu Akhir Dealer:
- The Ace of Spades (11 poin)
- The Two of Diamonds (2 poin)
- The Four of Clubs (4 poin)
Total Poin Dealer: 17

=== HASIL PERTANDINGAN ===
Permainan SERI (Tie) pada 17 poin!
```

> **Penjelasan Logika Penting:**
> * **Penyesuaian *Ace* (`adjustForAce`):** Pada contoh di atas, saat pemain memegang `7 + 9 = 16` lalu menarik `Ace` (`11`), total sementara menjadi `27` (`> 21`). *Method* `adjustForAce()` langsung mendeteksi `The Ace of Diamonds` dan menurunkan atribut `points`-nya dari `11` menjadi `1`, sehingga total poin pemain menjadi `17`.
> * **Batas *Array* `Hand` (`!isFull()`):** Karena spesifikasi kelas `Hand` menggunakan *array* statis berukuran `5`, pengecekan `!isFull()` memastikan baik pemain maupun *Dealer* tidak pernah mengambil kartu ke-6 yang dapat memicu `ArrayIndexOutOfBoundsException`.