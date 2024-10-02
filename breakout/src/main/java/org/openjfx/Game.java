package org.openjfx;

public class Game {

    private boolean started = false;
    private int score = 0;
    
    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
    
}
