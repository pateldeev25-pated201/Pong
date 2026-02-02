/*
Name: Deev Patel, Matti Goldstein
Course: ICS4UE
Date: 4/05/23
Teacher: Mr. Naccarato
Description: This program recreates the game of pong using Java
*/
package first;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        // Object and variable initialization
        Menu menu = new Menu();
        Draw draw = new Draw();

        // JFrame initialization
        int height = 500;
        int width = 500;
        JFrame frame = new JFrame("Pong against the super smart AI ChatGPT :D 💙💙💙");
        frame.add(draw);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width, height);
        frame.setVisible(true);
        frame.setResizable(false);

        // running the game loop
        draw.run();
    }
}
