import javax.swing.*;
import java.awt.*;

public class FlappyBird extends JFrame {

    public FlappyBird(){
        super("Flappy Bird");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(new FlappyPanel());
        this.pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = screenSize.width / 2 - getWidth() / 2;
        int y = screenSize.height / 2 - getHeight() / 2;
        this.setLocation(x, y);
    }
}
