import java.awt.*;
import java.awt.geom.Rectangle2D;

public class StartPanel extends Rectangle {
    public StartPanel(){
        super(75,100,250,150);
    }

    //creates start panel
    public void starting(String s, Graphics g2d){
        Font font = new Font ("SansSerif", Font.PLAIN, 20);
        Font font2 = new Font ("SansSerif", Font.PLAIN, 17);
        Rectangle2D textBox = font.getStringBounds(s, g2d.getFontMetrics().getFontRenderContext());
        g2d.setFont(font);
        g2d.setColor(Color.black);
        g2d.drawString("Welcome to Flappy Bird!", x +9, y+40);
        g2d.setFont(font2);
        g2d.drawString("click the SPACE bar to begin", x +5, y+80);
    }

    public void drawSelf(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fill(this);
        starting("test", g);
    }
}
