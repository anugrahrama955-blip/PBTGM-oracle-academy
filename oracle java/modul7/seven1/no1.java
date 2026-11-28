## 1. Membuat Class Sederhana `Shape`

```java
public class Shape {
    private int numSides;
    private boolean regular;

    // Default constructor
    public Shape() {
        this.numSides = 3;
        this.regular = false;
    }

    // Parameterized constructor
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    // Getter & Setter numSides
    public int getNumSides() {
        return numSides;
    }

    public void setNumSides(int numSides) {
        this.numSides = numSides;
    }

    // Getter & Setter regular
    public boolean isRegular() {
        return regular;
    }

    public void setRegular(boolean regular) {
        this.regular = regular;
    }
}## 1. Membuat Class Sederhana `Shape`

```java
public class Shape {
    private int numSides;
    private boolean regular;

    // Default constructor
    public Shape() {
        this.numSides = 3;
        this.regular = false;
    }

    // Parameterized constructor
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    // Getter & Setter numSides
    public int getNumSides() {
        return numSides;
    }

    public void setNumSides(int numSides) {
        this.numSides = numSides;
    }

    // Getter & Setter regular
    public boolean isRegular() {
        return regular;
    }

    public void setRegular(boolean regular) {
        this.regular = regular;
    }
}