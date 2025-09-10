import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Line2D;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class FlappyPanel extends JPanel {

    public static final int PANEL_WIDTH = 400;
    public static final int PANEL_HEIGHT = 500;
    public static final Line2D TOP = new Line2D.Double(0,0,PANEL_WIDTH,0);
    public static final Line2D BOTTOM = new Line2D.Double(0,PANEL_HEIGHT-95,PANEL_WIDTH,PANEL_HEIGHT-95);
    public static boolean game;

    private Image dropImg;
    private Image bkgdImage; // and HAS-A background image
    private Image birdImg;
    private boolean start;

    public static int score = 0;
    public static ArrayList<Pole> tPoles;
    public static ArrayList<Pole> bPoles;

    private Bird bird;
    private EndPanel end = new EndPanel();
    private StartPanel startP = new StartPanel();
    public static ArrayList<Crap> craps = new ArrayList<Crap>();
    //public static Crap crap;

    public FlappyPanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        try {
            bkgdImage = ImageIO.read(new File("FBbackground.png"));
        } catch (IOException e) {
            System.out.println("Couldn't open background image file; field remains null.");
        }
        this.setFocusable(true);

        tPoles = new ArrayList<>();
        bPoles = new ArrayList<>();
        int rand = (int)(Math.random() * 250)+ 20;
        tPoles.add(0, new Pole(400, 0,rand));
        bPoles.add(0, new Pole(400,rand+100,500-rand-120-95));
        tPoles.get(0).reset();
        bird = new Bird(30,210);
        StdAudio.getAudioInputStreamFromFile("mixkit-arrow-whoosh-1491.wav");

        Timer time = new Timer(5, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bird.update(tPoles,bPoles);
                //crap.update(bird);
                /*
                for(int i = 0; i< craps.size(); i++){
                    craps.get(i).update();
                    if(craps.get(i).getY()>PANEL_HEIGHT){
                        craps.remove(i);
                        i--;
                    }
                }
                 */
                if (Bird.play && start) {
                    for (Pole b : bPoles) {
                        b.update();
                    }
                    for (Pole t : tPoles) {
                        t.update();
                    }
                }
                repaint();
            }
        });
        time.start();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                if(Bird.play){
                    if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                        //Crap crap = new Crap (bird.getX(), bird.getY());
                        //craps.add(crap);
                        start = true;
                        bird.jump();
                        game = true;
                        increaseScore();
                        StdAudio.playInBackground("mixkit-arrow-whoosh-1491.wav");
                    }
                }
                if(e.getKeyCode() == KeyEvent.VK_R){
                    bird = new Bird(30,210);
                    start = !start;
                    tPoles.get(0).reset();
                    Bird.play = true;
                    score = 0;
                }
                repaint();
            }
            public void keyReleased(KeyEvent e){
                super.keyReleased( e);
                if(start) {
                    bird.fall();
                }
            }
        });

    }

    public void paint(Graphics g) {
        if (bkgdImage == null) {
            g.setColor(Color.BLUE);
            g.fillRect(0, 0, getWidth(), getHeight());
        } else {
            g.drawImage(bkgdImage, 0, 0, getWidth(), getHeight(), null);
        }
        /*
        for(Crap c : craps){
            c.drawImage(g);
        }
         */
        bird.drawImage(g, birdImg);

        for(Pole t : tPoles){
            t.drawSelf(g);
        }
        for(Pole b : bPoles){
            b.drawSelf(g);
        }
        if(!Bird.play) {
            end.drawSelf(g);
        }
        if(!start){
            startP.drawSelf(g);
        }
    }

    public void increaseScore(){
        for(int i = 0; i<tPoles.size();i++) {
            if(tPoles.get(i).getBounds().intersectsLine(0,0,0,PANEL_HEIGHT)){
                score++;
            }
        }
    }
}