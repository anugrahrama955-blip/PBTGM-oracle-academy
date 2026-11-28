## JF 7-4: Praktik (Warisan / Inheritance)

### 1. Modifikasi Applet `DrawShapes` (Hitam, Putih, Abu-abu)
Semua warna (`redColor`, `backgroundColor`, `blueColor`, `Color.CYAN`) diubah menjadi variasi `Color.BLACK`, `Color.WHITE`, `Color.GRAY`, `Color.LIGHT_GRAY`, atau `Color.DARK_GRAY`.

```java
import java.awt.*;
import java.applet.*;

public class DrawShapes extends Applet {
    Font font;
    Color monoPrimary;
    Color monoSecondary;
    Color backgroundColor;

    public void init() {
        font = new Font("Arial", Font.ITALIC, 18);
        monoPrimary = Color.BLACK;
        monoSecondary = Color.DARK_GRAY;
        backgroundColor = Color.WHITE;
        setBackground(backgroundColor);
    }

    public void paint(Graphics graph) {
        graph.setFont(font);
        graph.setColor(Color.BLACK);
        graph.drawString("Draw Shapes", 90, 20);

        graph.setColor(monoSecondary);
        graph.drawRect(120, 120, 120, 120);
        graph.fillRect(115, 115, 90, 90);

        graph.setColor(monoPrimary);
        graph.fillArc(110, 110, 50, 50, 0, 360);

        graph.setColor(Color.LIGHT_GRAY);
        graph.drawRect(50, 50, 50, 50);
        graph.fillRect(50, 50, 60, 60);
    }
}