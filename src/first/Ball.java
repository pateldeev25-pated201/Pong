package first;

import java.awt.*;
import javax.swing.*;

public class Ball {
    protected ImageIcon image; // ImageIcon variable to contain the ball sprite
    protected int x, y, sprtx, sprty, width, height, velx, vely; // integer variables for every property of the ball and
                                                                 // its viewing window

    public Ball(int x, int y, int width, int height, int velx, int vely, String file) {
        // setting values of variables
        this.x = x;
        this.y = y;
        sprtx = 0;
        sprty = 0;
        this.width = width;
        this.height = height;
        this.velx = velx;
        this.vely = vely;

        image = new ImageIcon(file); // creating a new image containing the ball sprite
        image = new ImageIcon(image.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT)); // creating a new
                                                                                                       // image of the
                                                                                                       // scaled-down
                                                                                                       // ball sprite
    }

    // method to draw the ball (and it's viewing window) with all the provided and
    // set variables
    public void drawSprite(Graphics g) {
        g.drawImage(image.getImage(), x, y, x + width, y + height, sprtx, sprty, sprtx + width, sprty + height, null);
    }
}
