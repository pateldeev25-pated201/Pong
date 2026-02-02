package first;

import javax.swing.*;
import java.awt.*;

public class Paddle {
    protected ImageIcon image; // ImageIcon variable to contain the paddle sprite
    protected int x, y, sprtx, sprty, width, height; // integer variables for every property of the paddle and its
                                                     // viewing window

    public Paddle(int x, int y) {
        // setting values of variables
        this.x = x;
        this.y = y;
        sprtx = 0;
        sprty = 0;
        width = 20;
        height = 80;

        image = new ImageIcon("paddle.png"); // creating a new image containing the paddle sprite
        image = new ImageIcon(image.getImage().getScaledInstance(20, 80, Image.SCALE_DEFAULT)); // creating a new image
                                                                                                // of the scaled-down
                                                                                                // paddle sprite
    }

    // method to draw the paddle (and it's viewing window) with all the provided and
    // set variables
    public void drawSprite(Graphics g) {
        g.drawImage(image.getImage(), x, y, x + width, y + height, sprtx, sprty, sprtx + width, sprty + height, null);
    }

}