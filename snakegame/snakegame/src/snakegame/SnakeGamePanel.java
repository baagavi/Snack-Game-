package snakegame;
import java.awt.*;
import java.awt.event.*;
import java.sql.Time;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.*;
import java.util.Random;

public class SnakeGamePanel extends JPanel implements ActionListener{



	static final int SCORE_HEIGHT = 50;
    static final int PANEL_WIDTH = 500;
    static final int PANEL_HEIGHT = 500;
    static final int CELL_SIZE = 10;
    static final int PANEL_UNITS = (PANEL_WIDTH*PANEL_HEIGHT)/(CELL_SIZE*CELL_SIZE);
    static final int GAME_SPEED = 100;


    final int x[] = new int[PANEL_UNITS];
    final int y[] = new int[PANEL_UNITS];

    int snakeLength = 2;
    int score;


    
    int foodX;
    int foodY;

    //Direction of the snake ,Every direction is represented using a character like 'R' is for Right
    char direction = 'R';

    //A game flag to know whether the game is running or not
    boolean running = false;

    
    Timer timer;//Declaring the timer variable to use later
    Random random;//Declaring the random variable to use later
    
    
    SnakeGamePanel(){

        random = new Random();
        
        //setting the size,background focusability and of the panel 
        this.setPreferredSize(new Dimension(PANEL_WIDTH,PANEL_HEIGHT));

        this.setBackground(Color.black);

        this.setFocusable(true);

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        direction = 'L';
                        break;
                    case KeyEvent.VK_RIGHT:
                        direction = 'R';
                        break;
                    case KeyEvent.VK_UP:
                        direction = 'U';
                        break;
                    case KeyEvent.VK_DOWN:
                        direction = 'D';
                        break;
                }
            }
        });
        startGame();//calling to start the game

    }
    
    public void startGame() {

        newFood();
        direction = 'R';
//        bodyParts = 6;
        score = 0;

        // Position the snake below the score
        y[0] = SCORE_HEIGHT;

        running = true;

        timer = new Timer(GAME_SPEED,this);

        timer.start();

    }
    
  //method to generate new location for the food;
    public void newFood(){

        foodX = random.nextInt((int)(PANEL_WIDTH/CELL_SIZE))*CELL_SIZE;
        int minY = SCORE_HEIGHT / CELL_SIZE; 
        int maxY = (PANEL_HEIGHT / CELL_SIZE) - 1;

        foodY = random.nextInt((int)(PANEL_HEIGHT/CELL_SIZE))*CELL_SIZE;

    }
    
    public void paintComponent(Graphics g) {

        super.paintComponent(g);
        
        if(running) {
                        
            g.setColor(Color.cyan);

            g.fillOval(foodX, foodY, CELL_SIZE, CELL_SIZE);

        

            for(int i = 0; i< snakeLength;i++) {

                g.setColor(Color.red);

                g.fillOval(x[i], y[i], CELL_SIZE, CELL_SIZE);
            }

            g.setColor(Color.red);

            g.setFont( new Font("Arial",Font.BOLD, 40));

            FontMetrics metrics = getFontMetrics(g.getFont());

            g.drawString("Score: "+score, (PANEL_WIDTH - metrics.stringWidth("Score: "+score))/2, g.getFont().getSize());

        }

        else {

            gameOver(g);

        }



    }
    
    public void paintComponentt(Graphics g) {

        super.paintComponent(g);
        
        if(running) {
                        
            g.setColor(Color.cyan);

            g.fillOval(foodX, foodY, CELL_SIZE, CELL_SIZE);

        

            for(int i = 0; i< snakeLength;i++) {

                g.setColor(Color.red);

                g.fillOval(x[i], y[i], CELL_SIZE, CELL_SIZE);
            }

            g.setColor(Color.red);

            g.setFont( new Font("Arial",Font.BOLD, 40));

            FontMetrics metrics = getFontMetrics(g.getFont());

            g.drawString("Score: "+score, (PANEL_WIDTH - metrics.stringWidth("Score: "+score))/2, g.getFont().getSize());

        }

        else {

            gameOver(g);

        }



    }
    
    public void move() {
        for (int i = snakeLength; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case 'U':
                y[0] = y[0] - CELL_SIZE;
                break;
            case 'D':
                y[0] = y[0] + CELL_SIZE;
                break;
            case 'L':
                x[0] = x[0] - CELL_SIZE;
                break;
            case 'R':
                x[0] = x[0] + CELL_SIZE;
                break;
        }
    }
        
        public void checkFood() {

            if((x[0] == foodX) && (y[0] == foodY)) {
                snakeLength++;
                score++;
                newFood();
            }
        }
        
        public void gameOver(Graphics g) {

            //Score text 

            g.setColor(Color.red);

            g.setFont( new Font("Ink Free",Font.BOLD, 40));

            FontMetrics metrics1 = getFontMetrics(g.getFont());

            g.drawString("Score: "+score, (PANEL_WIDTH - metrics1.stringWidth("Score: "+score))/2, g.getFont().getSize());

            //Game Over text

            g.setColor(Color.red);

            g.setFont( new Font("Ink Free",Font.BOLD, 75));

            FontMetrics metrics2 = getFontMetrics(g.getFont());

            g.drawString("Game Over", (PANEL_WIDTH - metrics2.stringWidth("Game Over"))/2, PANEL_HEIGHT/2);
            
            

        }
        
        @Override
        public void actionPerformed(ActionEvent e) {

            if(running) {
                move();
                checkFood();
                checkCollisions();
            }
            repaint();
        }
        
        private void checkCollisions() {
            // Check if head collides with body
            for (int i = snakeLength; i > 0; i--) {
                if (x[0] == x[i] && y[0] == y[i]) {
                    running = false;
                }
            }
            if (y[0] < SCORE_HEIGHT) {
                running = false;
            }

            // Check if head touches left border
            if (x[0] < 0) {
                running = false;
            }
            // Right border
            if (x[0] >= PANEL_WIDTH) {
                running = false;
            }
            // Top border
            if (y[0] < 0) {
                running = false;
            }
            // Bottom border
            if (y[0] >= PANEL_HEIGHT) {
                running = false;
            }

            if (!running) {
                timer.stop();
            }
        }
		}
            