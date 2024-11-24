package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class RacketTest {

    @Test 
    public void testCollisionWithBall() {
        Ball ball = new Ball(500, 500);
        ball.setSize(10);
        Racket racket = new Racket(500, 500);
        racket.setWidth(100);
        racket.setHeight(10);

        assertTrue(racket.isCollidingBall(ball));

        racket.setxPos(ball.getxPos()+ball.getSize());
        assertTrue(racket.isCollidingBall(ball));
        
        racket.setxPos(ball.getxPos()+ball.getSize()/2-100);
        assertFalse(racket.isCollidingBall(ball));
    }   
    
    @Test
    public void testBallBounce() {
        
        Ball ball = new Ball(0, -100);
        ball.setSize(10);
        ball.setxSpeed(5);
        Racket racket = new Racket(0, -100);
        racket.setWidth(100);
        racket.setHeight(10);

        assertTrue(ball.getDirectionY() > 0);
        
        racket.bounceBall(ball);
        assertTrue(ball.getDirectionY() < 0);
        assertTrue(ball.getDirectionX() == 0);

    }

    @Test
    public void testExceedsLeftBorder() {
        Racket racket = new Racket(-51, 0);
        racket.setWidth(100);
        racket.setHeight(10);
        assertTrue(racket.exceedsLeftBorder());

        racket.setxPos(100);
        assertFalse(racket.exceedsLeftBorder()); 
    }

    @Test
    public void testExceedsRightBorder() {
        
        int windowWidth = Window.width;
        Racket racket = new Racket(-100, 0);
        racket.setWidth(100);
        racket.setHeight(10);
        assertFalse(racket.exceedsRightBorder());

        racket.setxPos(windowWidth+racket.getMiddle());
        assertTrue(racket.exceedsRightBorder()); 
    }

    
    
}
