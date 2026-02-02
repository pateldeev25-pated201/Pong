package first;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Rectangle;
import java.util.Random;

public class Draw extends JPanel implements KeyListener {
    // Object and variable initialization
    int score1 = 0; // Score counters
    int score2 = 0;
    boolean collisionTrigger = true; // this trigger allows the ball to only collide with the paddle once at a time
    boolean collisionTrigger2 = false; // this allows the ball to only collide with the top or bottom of the screen
                                       // once at a time
    int random; // random number used to decide how the ball's velocity is incremented
    int random2;// random2 is to decide wether the ball spawns moving up or down after a point
                // is scored
    int random3; // random3 is for quantum tunneling
    int random4; // for incrementing y velocity
    Random rand = new Random();
    Ball ball = new Ball(239, 239, 20, 20, 0, 0, "ball.png");
    Ball egg = new Ball(90, 100, 300, 160, 0, 0, "egg.jpg");
    Paddle paddle1 = new Paddle(0, 209);
    Paddle paddle2 = new Paddle(466, 209);
    // creating rectangles for collision detection, the rectangles are made to be
    // the same size as the sprites and is constantly updated to be on top of the
    // spritres
    Rectangle paddle1Rect = new Rectangle(paddle1.x, paddle1.y, paddle1.width, paddle1.height);
    Rectangle paddle2Rect = new Rectangle(paddle2.x, paddle2.y, paddle2.width, paddle2.height);
    Rectangle ballRect = new Rectangle(ball.x, ball.y, ball.width, ball.height);
    boolean started = false; // boolean for game state
    boolean singleplayer = true; // boolean for if singleplayer or multiplayer
    boolean selected = true; // boolean for if the singleplayer option is currently selected on the menu

    public Draw() {
        // Add keylistener to the Jpanel
        super(); // referencing the parent JPanel class
        super.setFocusable(true);
        super.addKeyListener(this);
    }

    public void paint(Graphics g) {
        g.setColor(Color.BLACK); // setting background colour to black
        g.fillRect(0, 0, 500, 500); // creating background rectangle

        // paint start screen if the game started boolean if false
        if (!started) {
            // draw egg
            egg.drawSprite(g);
            // drawing the start screen with the option to select singleplayer or
            // multiplayer
            g.setColor(Color.white);
            g.setFont(new Font("Comic Sans MS", Font.PLAIN, 30));
            g.drawString("How many players are there?", 50, 50);
            g.setFont(new Font("Comic Sans MS", Font.PLAIN, 25));
            // option that is currently selected (1-player or 2-player) is highlighted in
            // blue
            if (selected) {
                g.setColor(Color.blue);
            }
            g.drawString("Press 1 for singleplayer (vs. AI)", 75, 325);
            g.setColor(Color.white);
            if (!selected) {
                g.setColor(Color.blue);
            }
            g.drawString("Press 2 for multiplayer", 115, 375);
            g.setColor(Color.white);
            g.drawString("Press Enter to Start", 125, 425);
        } else // otherwise paint game screen
        {
            ball.drawSprite(g); // calling the method to draw the ball sprite
            paddle1.drawSprite(g); // calling the method to draw the paddle sprites
            paddle2.drawSprite(g);
            g.setFont(new Font("Comic Sans MS", Font.PLAIN, 50)); // setting font and colour for scores
            g.setColor(Color.white);
            g.drawString(Integer.toString(score1), 125, 50); // printing scores
            g.drawString(Integer.toString(score2), 360, 50);
        }

    }

    public void update() {
        ball.x += ball.velx; // Moving the ball
        ball.y += ball.vely;
        ballRect.setBounds(ball.x, ball.y, ball.width, ball.height); // updating the location of the ball rectangle
    }

    public void run() {
        // Game loop, taken from minecraft
        long now = System.nanoTime();
        long lastTime = System.nanoTime();
        double amountOfTicks = 60.0;
        double ns = 1000000000 / amountOfTicks;
        double delta = 0;

        // game loop runs until a player wins
        while (score1 < 10 || score2 < 10) {
            // as long as the game hasn't started the ball is set to its default position
            // and won't move
            if (!started) {
                repaint();
                ball.velx = 0;
                ball.vely = 0;
                ball.x = 239;
                ball.y = 239;
            }
            // if the game has started and the ball is not moving, make it start moving
            else if (started && ball.velx == 0 && ball.vely == 0) {
                ball.velx = 1;
                ball.vely = -1;
            }

            now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;
            if (delta >= 1) {
                update();
                checkCollision();
                repaint();
                delta--;
            }

            ChatGPT(singleplayer);

            // if statements to check if a player has won and display it in a message box
            if (score1 >= 10) {
                JOptionPane.showMessageDialog(null, "Player 1 wins!");
                break;
            }
            if (score2 >= 10) {
                JOptionPane.showMessageDialog(null, "Player 2 wins!");
                break;
            }
        }
    }

    // checks for collisions between the ball and the paddles
    public void checkCollision() {
        // check if the ball is touching the top or bottom screen borders
        if ((ball.y <= 0 || ball.y + ball.height >= 466) && (ball.y <= 0 && !collisionTrigger2)
                || (ball.y + ball.height >= 466 && collisionTrigger2)) {
            ball.vely = -ball.vely; // ball's y velocity is reversed
            collisionTrigger2 = !collisionTrigger2; // collision trigger is set to true to prevent the ball from
                                                    // colliding with the top or bottom of the screen multiple times

            // incrementing y velocity of the balL
            random4 = rand.nextInt(5);
            if (random4 == 0 && ball.vely > 0) {
                ball.vely++;
            } else if (random4 == 0 && ball.vely < 0) {
                ball.vely--;
            }

        }

        // if the ball collides with the paddle
        if (paddle1Rect.intersects(ballRect) && !collisionTrigger) {
            random3 = rand.nextInt(2147483647); // random number is generated to decide wether the ball will quantum
                                                // tunnel
            if (random3 == 0) // if the random number is 0, the ball will quantum tunnel
            {
                ball.x = -1 - ball.width; // ball is teleported past the paddle
                ballRect.setBounds(ball.x, ball.y, ball.width, ball.height); // rectangle is updated to be on top of the
                                                                             // ball
                System.out.println("Quantum Tunneling!!!"); // Quantum Tunneling
            } else {
                ball.velx = -ball.velx; // ball's x velocity is reversed
                ball.x += ball.velx; // ball is moved in the opposite direction to prevent the ball from getting
                                     // stuck in the paddle
                ballRect.setBounds(ball.x, ball.y, ball.width, ball.height); // updating the location of the ball
                                                                             // rectangle
                collisionTrigger = !collisionTrigger; // collision trigger is set to true to prevent the ball from
                                                      // colliding with the paddle multiple times
                random = rand.nextInt(5); // random number is generated to decide how the ball's velocity is incremented
                // if the random number is 0, the ball's velocity is incremented by 1
                if (ball.velx < 0 && random == 0 && ball.velx < 19 && ball.velx > -19) {
                    ball.velx--;
                } else if (ball.velx > 0 && random == 0 && ball.velx < 19 && ball.velx > -19) {
                    ball.velx++;
                }
            }
        }
        // same as the method above but for the other paddle
        else if (paddle2Rect.intersects(ballRect) && collisionTrigger) {
            random3 = rand.nextInt(2147483647);
            if (random3 == 0) {
                ball.x = 500;
                ballRect.setBounds(ball.x, ball.y, ball.width, ball.height);
                System.out.println("Quantum Tunneling!!!");
            } else {
                ball.velx = -ball.velx;
                ball.x += ball.velx;
                ballRect.setBounds(ball.x, ball.y, ball.width, ball.height);
                collisionTrigger = !collisionTrigger;
                if (ball.velx < 0 && random == 0 && ball.velx < 19 && ball.velx > -19) {
                    ball.velx--;
                } else if (ball.velx > 0 && random == 0 && ball.velx < 19 && ball.velx > -19) {
                    ball.velx++;
                }
            }
        }

        // if the ball hits either of the side walls, the opposite player's score is
        // incremented and the ball's velocity will be set to go to their side
        else if (ball.x <= 0 || ball.x >= 466) {
            if (ball.x <= 0) {
                score2++;
                ball.velx = 1;
                collisionTrigger = !collisionTrigger; // switching the collision trigger
            } else if (ball.x >= 466) {
                score1++;
                ball.velx = -1;
                collisionTrigger = !collisionTrigger;
            }
            // resets the ball and paddle positions based on the dimensions of the frame,
            // ball and paddles (eg. ball.x is set to be half of the frame width - half of
            // the ball width since we are setting the top left pixel)
            ball.x = Math.floorDiv(500 - 1, 2) - Math.floorDiv(ball.width, 2);
            ball.y = Math.floorDiv(500 - 1, 2) - Math.floorDiv(ball.height, 2);
            paddle1.y = Math.floorDiv(500 - 1, 2) - Math.floorDiv(paddle1.height, 2);
            paddle2.y = Math.floorDiv(500 - 1, 2) - Math.floorDiv(paddle2.height, 2);
            random2 = rand.nextInt(2); // random number is generated to decide if the ball moves up or down when it
                                       // spawns
            if (random2 == 0) {
                ball.vely = 1;
                collisionTrigger2 = true;
            } else {
                ball.vely = -1;
                collisionTrigger2 = false;
            }
            // updating the location of the paddle and ball rectangles
            paddle1Rect.setBounds(paddle1.x, paddle1.y, paddle1.width, paddle1.height);
            paddle2Rect.setBounds(paddle2.x, paddle2.y, paddle2.width, paddle2.height);
            ballRect.setBounds(ball.x, ball.y, ball.width, ball.height);
            repaint();
        }
    }

    // AI method
    public void ChatGPT(boolean singleplayer) {
        if (singleplayer) {
            // if the ai paddle is above the ball, the ai paddle is moved down
            if (paddle2.y < ball.y) {
                // if the paddle is not touching the bottom of the screen, it is moved down
                if (paddle2.y < 389) {
                    // the paddle is moved down by 10 pixels
                    paddle2.y += 1;
                    paddle2Rect.setBounds(paddle2.x, paddle2.y, paddle2.width, paddle2.height); // the location of the
                                                                                                // paddle rectangle is
                                                                                                // updated
                }
            }
            // if the ai paddle is below the ball, the ai paddle is moved up
            else if (paddle2.y > ball.y - ball.height) {
                // if the paddle is not touching the top of the screen, it is moved up
                if (paddle2.y > 0) {
                    // the paddle is moved up by 10 pixels
                    paddle2.y -= 1;
                    paddle2Rect.setBounds(paddle2.x, paddle2.y, paddle2.width, paddle2.height); // the location of the
                                                                                                // paddle rectangle is
                                                                                                // updated
                }
            }
        }
    }

    // KeyListener methods that implement keystrokes into the game
    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
        // only listens to the paddle inputs if the game has started
        if (started) {
            // move paddle 1 up
            if (e.getKeyCode() == KeyEvent.VK_W) {
                // if the paddle is not touching the top of the screen, it is moved up
                if (paddle1.y > 0) {
                    // the paddle is moved up by 10 pixels
                    paddle1.y -= 20;
                    paddle1Rect.setBounds(paddle1.x, paddle1.y, paddle1.width, paddle1.height); // the location of the
                                                                                                // paddle rectangle is
                                                                                                // updated
                }

            }
            // move paddle 1 down
            else if (e.getKeyCode() == KeyEvent.VK_S) {
                if (paddle1.y < 389) {
                    // the paddle is moved down by 10 pixels
                    paddle1.y += 20;
                    paddle1Rect.setBounds(paddle1.x, paddle1.y, paddle1.width, paddle1.height); // the location of the
                                                                                                // paddle rectangle is
                                                                                                // updated
                }
            }

            // move paddle 2 up
            if (e.getKeyCode() == KeyEvent.VK_UP && !singleplayer) {
                // if the paddle is not touching the top of the screen, it is moved up
                if (paddle2.y > 0) {
                    // the paddle is moved up by 10 pixels
                    paddle2.y -= 20;
                    paddle2Rect.setBounds(paddle2.x, paddle2.y, paddle2.width, paddle2.height); // the location of the
                                                                                                // paddle rectangle is
                                                                                                // updated
                }
            }
            // move paddle 2 down
            else if (e.getKeyCode() == KeyEvent.VK_DOWN && !singleplayer) {
                // if the paddle is not touching the bottom of the screen, it is moved down
                if (paddle2.y < 389) {
                    // the paddle is moved down by 10 pixels
                    paddle2.y += 20;
                    paddle2Rect.setBounds(paddle2.x, paddle2.y, paddle2.width, paddle2.height);
                }
            }
        }
        // listens to selection inputs if the game hasn't started
        else {
            // setting the singleplayer and singleplayer selected booleans to true
            if (e.getKeyCode() == KeyEvent.VK_1) {
                singleplayer = true;
                selected = true;
            } else if (e.getKeyCode() == KeyEvent.VK_2) {
                singleplayer = false;
                selected = false;
            }
            // starting the game upon Enter being inputted
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                started = true;
            }
        }

        // Updates the graphics
        repaint();
    }

    // Methods that are not used but are required to be implemented
    @Override
    public void keyReleased(java.awt.event.KeyEvent e) {
        // TODO Auto-generated method stub
    }

    @Override
    public void keyTyped(java.awt.event.KeyEvent e) {
        // TODO Auto-generated method stub
    }
}
