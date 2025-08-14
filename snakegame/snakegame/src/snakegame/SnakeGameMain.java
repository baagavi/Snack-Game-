
package snakegame;

import javax.swing.JFrame;

public class SnakeGameMain {

    public static void main(String[] args) {
        
        JFrame snakeGameFrame = new JFrame();

        snakeGameFrame.add(new SnakeGamePanel());

        snakeGameFrame.setTitle("SnakeGame by DataFlair");

        snakeGameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        snakeGameFrame.setResizable(true);

        snakeGameFrame.pack();

        snakeGameFrame.setVisible(true);

        snakeGameFrame.setLocationRelativeTo(null);

        
    }

}