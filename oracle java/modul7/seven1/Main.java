import java.util.ArrayList;
import java.util.Scanner;

class Card {
    String suit, name;
    int points;

    Card(int n1, int n2) {
        switch (n1) {
            case 1:
                this.suit = "Spades";
                break;
            case 2:
                this.suit = "Hearts";
                break;
            case 3:
                this.suit = "Diamonds";
                break;
            case 4:
                this.suit = "Clubs";
                break;
            default:
                this.suit = "Spades";
                break;
        }

        switch (n2) {
            case 1:
                this.name = "Ace";
                this.points = 1;
                break;
            case 11:
                this.name = "Jack";
                this.points = 10;
                break;
            case 12:
                this.name = "Queen";
                this.points = 10;
                break;
            case 13:
                this.name = "King";
                this.points = 10;
                break;
            default:
                this.name = String.valueOf(n2);
                this.points = n2;
                break;
        }
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public String getSuit() {
        return suit;
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}

public class Main {
    private static Card drawRandomCard() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    private static int calculateTotalPoints(ArrayList<Card> hand) {
        int total = 0;
        for (Card c : hand) {
            total += c.getPoints();
        }
        return total;
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Card> hand = new ArrayList<>();

        Card card1 = drawRandomCard();
        Card card2 = drawRandomCard();
        hand.add(card1);
        hand.add(card2);

        System.out.println(card1);
        System.out.println(card2);

        // a. Tampilkan total nilai poin untuk dua kartu acak tersebut
        int totalPoints = calculateTotalPoints(hand);
        System.out.println("Total poin awal: " + totalPoints);

        // b. Tanyakan apakah pengguna ingin kartu lagi (untuk kartu ke-3 / 3 kartu dalam hand)
        if (totalPoints <= 21 && hand.size() < 5) {
            System.out.print("Apakah Anda ingin kartu lagi? (ya/tidak): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("ya") || answer.equals("y") || answer.equals("yes")) {
                Card card3 = drawRandomCard();
                hand.add(card3);
                totalPoints = calculateTotalPoints(hand);

                System.out.println("Kartu baru: " + card3);
                System.out.println("Kartu dalam Hand (3 kartu):");
                for (int i = 0; i < hand.size(); i++) {
                    Card c = hand.get(i);
                    System.out.println((i + 1) + ". " + c + " - Poin: " + c.getPoints());
                }
                System.out.println("Total poin saat ini: " + totalPoints);

                // c. Loop hingga poin > 21, pengguna berhenti, atau total kartu mencapai 5
                while (totalPoints <= 21 && hand.size() < 5) {
                    System.out.print("Apakah Anda ingin menambah kartu lagi? (ya/tidak): ");
                    String nextAnswer = scanner.nextLine().trim().toLowerCase();

                    if (!(nextAnswer.equals("ya") || nextAnswer.equals("y") || nextAnswer.equals("yes"))) {
                        break;
                    }

                    Card nextCard = drawRandomCard();
                    hand.add(nextCard);
                    totalPoints = calculateTotalPoints(hand);

                    System.out.println("Kartu baru: " + nextCard + " (" + nextCard.getPoints() + " poin)");
                    System.out.println("Total poin: " + totalPoints + " | Jumlah kartu di Hand: " + hand.size());
                }
            }
        }

        System.out.println("\n--- Ringkasan Hand Akhir ---");
        for (int i = 0; i < hand.size(); i++) {
            Card c = hand.get(i);
            System.out.println((i + 1) + ". " + c + " (" + c.getPoints() + " poin)");
        }
        System.out.println("Total kartu: " + hand.size());
        System.out.println("Total poin akhir: " + totalPoints);

        if (totalPoints > 21) {
            System.out.println("Jumlah poin melebihi 21.");
        } else if (hand.size() == 5) {
            System.out.println("Total kartu telah mencapai 5.");
        }

        scanner.close();
    }
}