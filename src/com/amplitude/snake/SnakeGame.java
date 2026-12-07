package com.amplitude.snake;

import java.util.List;
import java.util.Random;

/**
 * A Snake class that keeps track of the board state. Needs to track the following 3 things:
 *   1. score (int): number of apples eaten, initialized to 0
 *   2. snake (List of Point): list of points representing the snake's current position
 *   3. apple (Point): current location of the apple
 */
public class SnakeGame {

    /**
     * 2 requirements:
     *    1. initialize score to 0
     *    2. generate a random apple somewhere on the board but not on the initialSnake position
     *
     * Args:
     *    rows (int): number of rows of the board
     *    cols (int): number of columns of the board
     *    initialSnake (List of Point): list of points representing snake's initial position ordered by tail first and head last
     *    initialDirection (int): a value between 0-3 representing snake's initial direction (0-Up, 1-Right, 2-Down, 3-left)
     */

    int rows;
    int cols;
    List<Point> snake;
    int currentDirection;
    Random random;
    int score;
    Point currentApple;

    public SnakeGame(int rows, int cols, List<Point> initialSnake, int initialDirection) {
        this.rows = rows;
        this.cols = cols;
        this.snake = initialSnake;
        this.currentDirection = initialDirection;
        this.random = new Random();
        this.score = score;
        this.currentApple = generateApple();
    }

    // getter function that returns list of points representing snake's current position
    public List<Point> getSnake() {
        return this.snake;
    }

    // getter function that returns current apple's position
    public Point getApple() {
        return this.currentApple;
    }

    private Point generateApple(){
        while(true){
            int appleX = this.random.nextInt(this.rows);
            int appleY = this.random.nextInt(this.cols);
            Point point = new Point(appleX, appleY);
            if(!this.snake.contains(point)){
                return point;
            }
        }
    }

    // getter function that returns current score
    public int getScore() {
        return this.score;
    }

    /**
     * Handle user direction arrow key presses to change snake's direction.
     * Ignore command inputs that are opposite the snake's current direction (ex: ignore down if going up)
     *
     * Args:
     *     command (int): a value between 0-4 representing snake's new direction (0-Up, 1-Right, 2-Down, 3-left, 4-zoom)
     */
    public void input(int command) {

        if(command == 0 && this.currentDirection != 2){
            this.currentDirection = command;
        }
        else if(command == 1 && this.currentDirection != 3){
            this.currentDirection = command;
        }
        else if(command == 2 && this.currentDirection != 0){
            this.currentDirection = command;
        }
        else if(command == 3 && this.currentDirection != 1){
            this.currentDirection = command;
        }
    }

    private void move(){

    }

    /**
     * Increment snake board state by 1 - move the snake forward in current direction by 1 point.
     * Handle apple eating:
     *     1. If the snake moves into the square with the apple, the snake grows longer by 1
     *     2. Generate a new random apple somewhere else on the board and not in the snake
     *     3. Increment score by 1
     *
     * Returns:
     *     true if game continues
     *     false if snake collides with self or one of the walls
     */
    public boolean tick() {
        int nextX = this.snake.getLast().row;
        int nextY = this.snake.getLast().col;
        if(this.currentDirection == 0){
            nextX -= 1;
        }
        else if(this.currentDirection == 1){
            nextY += 1;
        }
        else if(this.currentDirection == 2){
            nextX += 1;
        }
        else if(this.currentDirection == 3){
            nextY -= 1;
        }

        if(nextX < 0 || nextX == rows || nextY < 0 || nextY == cols){
            return false;
        }

        Point nextPoint = new Point(nextX, nextY);
        if(this.snake.contains(nextPoint)){
            return false;
        }

        if(nextPoint.equals(getApple())){
            this.score += 1;
            this.currentApple = generateApple();
        }
        else{
            this.snake.removeFirst();
        }
        this.snake.add(nextPoint);
        return true;
    }
}
