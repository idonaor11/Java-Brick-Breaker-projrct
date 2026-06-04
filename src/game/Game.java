package game;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import biuoop.KeyboardSensor;
import collisions.Collidable;
import collisions.GameEnvironment;
import geometry.Point;
import geometry.Rectangle;
import sprites.Block;
import sprites.Paddle;
import sprites.Sprite;
import sprites.SpriteCollection;
import sprites.ScoreIndicator;
import sprites.Ball;
import utils.BlockRemover;
import utils.ScoreTrackingListener;
import utils.BallRemover;


import java.awt.Color;

/**
 * The game.Game class initializes and runs a simple animation-based game.
 * It manages the game environment, sprites, blocks, paddle, and balls.
 */
public class Game {
    private final SpriteCollection sprites;
    private final GameEnvironment environment;
    private static final int HEIGHT = 600;
    private static final int WIDTH = 800;
    private GUI gui;
    private Sleeper sleeper;
    private Counter blockCounter;
    private Counter ballsCounter;
    private Counter score;

    /**
     * Constructs a new game.Game instance with empty sprite and environment collections.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
    }

    /**
     * Adds a collidable object to the game environment.
     * @param c the collidable to add.
     */
    public void addCollidable(Collidable c) {
        environment.addCollidable(c);
    }

    /**
     * Adds a sprite object to the game.
     * @param s the sprite to add.
     */
    public void addSprite(Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * Removes a collidable object to the game environment.
     * @param c the collidable to remove.
     */
    public void removeCollidable(Collidable c) {
        environment.removeCollidable(c);
    }

    /**
     * Removes a sprite object to the game.
     * @param s the sprite to remove.
     */
    public void removeSprite(Sprite s) {
        sprites.removeSprite(s);

    }

    /**
     * Initializes the game: creates background, walls, paddle, blocks, lines, and balls,
     * and adds them to the game.
     */
    public void initialize() {
        int width = 50, height = 25;
        int borderWidth = 30, borderHeight = 25, scoreY = 23;
        int paddleWidth = 95, paddleHeight = 6;
        int ballRadius = 3;
        int firstBlockTopX = 720, firstBlockTopY = 110;
        int numOfRows = 6;
        // the borders top left points
        Point t = new Point(0, scoreY), l = new Point(0, scoreY + borderWidth),
                r = new Point(770, scoreY + borderWidth), b = new Point(0, 0);

        gui = new GUI("game.Game", WIDTH, HEIGHT);
        sleeper = new Sleeper();
        KeyboardSensor keyboard = gui.getKeyboardSensor();
        // Death block
        Rectangle deathRec = new Rectangle(new Point(0, HEIGHT - 1.5 * paddleHeight), WIDTH, borderHeight);
        Block deathBlock = new Block(deathRec, Color.GRAY);
        deathBlock.addToGame(this);

        // Background
        Block backGround = new Block(new Point(borderWidth, borderHeight + scoreY),
                WIDTH - 2 * borderWidth, HEIGHT - borderHeight - scoreY, Color.blue);
        backGround.addToGameAsBackgroundOnly(this);

        // sprites.Paddle
        double centerX = (double) WIDTH / 2 - (double) paddleWidth / 2;
        Rectangle paddleBlock = new Rectangle(new Point(centerX, HEIGHT - 2 * paddleHeight),
                paddleWidth, paddleHeight);
        Paddle paddle = new Paddle(keyboard, paddleBlock);
        paddle.addToGame(this);

        // Walls
        Block score = new Block(b, WIDTH, scoreY, Color.white);
        score.addToGameAsBackgroundOnly(this);
        Block top = new Block(t, WIDTH, borderWidth, Color.darkGray);
        top.addToGameAsBackgroundOnly(this);
        Block left = new Block(l, borderWidth, HEIGHT - borderHeight, Color.darkGray);
        left.addToGameAsBackgroundOnly(this);
        Block right = new Block(r, borderWidth, HEIGHT - borderWidth, Color.darkGray);
        right.addToGameAsBackgroundOnly(this);
        // Blocks with varying colors
        this.blockCounter = new Counter(0);
        BlockRemover blockRemover = new BlockRemover(this, this.blockCounter);
        this.score = new Counter(0);
        this.addSprite(new ScoreIndicator(this.score));
        for (int i = 0; i < numOfRows; i++) {
            // different colors
            java.awt.Color newColor = Color.getHSBColor((float) i / numOfRows, 0.5F, 1.0F);
            for (int j = 0; j < 12 - i; j++) {
                Point point = new Point(firstBlockTopX - (width * j), firstBlockTopY + (height * i));
                Block block = new Block(point, width, height, newColor);
                block.addHitListener(blockRemover);
                block.addHitListener(new ScoreTrackingListener(this.score));
                block.addToGame(this);
                blockCounter.increase(1);
            }
        }
        ballsCounter = new Counter(3);
        deathBlock.addHitListener(new BallRemover(this, this.ballsCounter));
        // Balls
        Ball ball1 = new Ball(400, 580, ballRadius, Color.white);
        ball1.setVelocity(-2, 2);
        ball1.setGameEnvironment(this.environment);
        ball1.addToGame(this);

        Ball ball2 = new Ball(400, 580, ballRadius, Color.white);
        ball2.setVelocity(2, 3);
        ball2.setGameEnvironment(this.environment);
        ball2.addToGame(this);

        Ball ball3 = new Ball(400, 580, ballRadius, Color.white);
        ball3.setVelocity(3, 1);
        ball3.setGameEnvironment(this.environment);
        ball3.addToGame(this);
    }

    /**
     * Runs the game animation loop: draws all sprites, notifies time passed, and maintains timing.
     */
    public void run() {
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (blockCounter.getValue() > 0 && ballsCounter.getValue() > 0) {
            DrawSurface d = gui.getDrawSurface();
            long startTime = System.currentTimeMillis();

            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();

            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
        // Before we close the game prints the score
        if (blockCounter.getValue() != 0) {
            System.out.println("Game Over.\nYour score is: " + score.getValue());
        }
        if (blockCounter.getValue() == 0) {
            score.increase(100);
            System.out.println("You Win!\nYour score is: " + score.getValue());
        }
        gui.close();
    }
}
