import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.image.AffineTransformOp;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Bird extends Ellipse2D.Double {

    private int x = 30;
    private int y = 210;
    private Image birdImg;
    double[] speed; //x,y
    public static boolean play = true;

    public Bird(int x, int y){
        super(x,y,50,40);
        this.x = x;
        this.y = y;
        speed = new double[]{0, 0};
    }

    public void jump(){
        speed[1] = -5.3;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public void fall(){
        speed[1] = 2.3;
    }

    public void update(ArrayList<Pole> topPoles, ArrayList<Pole> bottomPoles){
        this.x += speed[0];
        this.y += speed[1];

        if(getBounds().intersectsLine(FlappyPanel.BOTTOM)){
            stop();
            play = false;
        }
        if(getBounds().intersectsLine(FlappyPanel.TOP)) {
            stop();
        }
        for(int i = 0; i<topPoles.size(); i++) {
            if (this.getBounds().intersects(bottomPoles.get(i).getBounds())||this.getBounds().intersects(topPoles.get(i).getBounds())) {
                stop();
                play = false;
            }
        }
    }

    //will stop bird movement
    private void stop() {
        speed[1] = 0;
    }

    public void drawImage(Graphics g, Image i){
        try {
            birdImg = ImageIO.read(new File("Bird2.png"));
        } catch (IOException e) {
            System.out.println("Couldn't open bird image file; field remains null.");
        }
        if (birdImg == null) {
            g.setColor(Color.PINK);
            g.fillRect(0, 0, 50, 50);
        } else {
            g.drawImage(birdImg,x , y, 40, 40, null);
        }
    }

}
