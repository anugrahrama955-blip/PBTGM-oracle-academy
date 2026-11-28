public class Card {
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
    public static void main(String args[]) {
        int suitNumber1 = (int) (Math.random() * 4.0 + 1);
        int faceNumber1 = (int) (Math.random() * 13.0 + 1);
        Card newCard = new Card(suitNumber1, faceNumber1);
        System.out.println(newCard);

        int suitNumber2 = (int) (Math.random() * 4.0 + 1);
        int faceNumber2 = (int) (Math.random() * 13.0 + 1);
        Card secondCard = new Card(suitNumber2, faceNumber2);
        System.out.println(secondCard);
    }
}