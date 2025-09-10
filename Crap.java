import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Crap extends Ellipse2D.Double {

    private Image drop;
    double[] fall; //x,y
    private double x;
    private double y;

    public Crap(double x, double y){
        super(x,y,50,40);
        fall = new double[]{0, 6};
        this.x = x;
        this.y = y;
    }

    public void jumping(){
        fall[1] = 7;
    }

    public void update() {
        //FlappyPanel.crap = new Crap(bird.getX()+5,bird.getY()+5);
        this.x += fall[0];
        this.y += fall[1];

    }

    public void drawImage(Graphics g){
        try {
            drop = ImageIO.read(new File("drop.png"));
        } catch (IOException e) {
            System.out.println("Couldn't open image file; field remains null.");
        }
        if (drop == null) {
            g.setColor(Color.PINK);
            g.fillRect(0, 0, 50, 50);
        } else {
            g.drawImage(drop,(int)x, (int)y, 20, 20, null);
        }
    }
}
