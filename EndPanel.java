import java.awt.*;
import java.awt.geom.Rectangle2D;

public class EndPanel extends Rectangle {

    public EndPanel(){
        super(75,100,250,150);
    }

    public void drawSelf(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fill(this);
        if(FlappyPanel.tPoles.get(10).intersectsLine(0,0,0,FlappyPanel.PANEL_HEIGHT)) {
            finish(FlappyPanel.score, g);
        }
        else{
            showValue(FlappyPanel.score, g);
        }
    }

    public void showValue(int score, Graphics g2d){
        Font font = new Font ("SansSerif", Font.PLAIN, 40);
        Font font2 = new Font ("SansSerif", Font.PLAIN, 20);
        Rectangle2D textBox = font.getStringBounds(String.valueOf(score), g2d.getFontMetrics().getFontRenderContext());
        g2d.setFont(font);
        g2d.setColor(Color.black);
        g2d.drawString("GAME OVER", (int)x +10, (int)y+50);
        g2d.drawString("score: "+score, (int)x +30, (int)y+100);
        g2d.setFont(font2);
        g2d.drawString("click R to play again", (int)x +20, (int)y+140);
    }

    //if you complete the game
    public void finish(int score, Graphics g2d){
        Font font = new Font ("SansSerif", Font.PLAIN, 40);
        Font font2 = new Font ("SansSerif", Font.PLAIN, 20);
        Rectangle2D textBox = font.getStringBounds(String.valueOf(score), g2d.getFontMetrics().getFontRenderContext());
        g2d.setFont(font);
        g2d.setColor(Color.black);
        g2d.drawString("YOU WIN", (int)x +10, (int)y+50);
        g2d.drawString("score: "+score, (int)x +30, (int)y+100);
        g2d.setFont(font2);
        g2d.drawString("click R to play again", (int)x +20, (int)y+140);
    }
}
