import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class Pole extends Rectangle {
    public static final int POLE_WIDTH = 50;
    private int topPoleLength;
    private int bottomPoleLength;

    private Color color;
    double[] pSpeed; //x,y

    public Pole(int x, int y,int rand){ // creates a pole
        super(x,y,45,rand);
        topPoleLength = rand;
        bottomPoleLength = rand - 100;
        color = createRandomColor();
        pSpeed = new double[]{0, 0};
    }

    private Color createRandomColor() {
        int r = (int)(Math.random()*256);
        int g = (int)(Math.random()*256);
        int b = (int)(Math.random()*256);
        Color c = new Color(r,g,b);
        return c;
    }

    public Color getColor(){
        return color;
    }

    public void update(){
        this.x += pSpeed[0];
        pSpeed[0] = -2.4;
        pSpeed[1] = 0;
    }

    public void drawSelf(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(color);
        g2d.fill(this);
    }

    //Resets game poles
    public void reset(){
        for(int i = 0; i < FlappyPanel.tPoles.size(); i++){
            int rand = (int)(Math.random() * 250)+ 20;
            FlappyPanel.tPoles.remove(i);
            FlappyPanel.bPoles.remove(i);
            i--;
        }
        for(int i = 0; i < 11; i++){
            int rand = (int)(Math.random() * 250)+ 20;
            FlappyPanel.tPoles.add(i, new Pole(400 + i*200, 0,rand));
            FlappyPanel.bPoles.add(i, new Pole(400+i*200,rand+100,500-rand-100-95));
        }
    }
}
