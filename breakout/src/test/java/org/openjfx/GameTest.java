package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.*;

public class GameTest {

    private Game game;

    @BeforeEach
    public void setup() {

        game = new Game(new BasicLevel(0, 0));
    }

    
    @Test
    public void testVictory() {
        Brick[][] bricks = game.getBricks();
        for (int i = 0; i < bricks.length; i++) {
            for (int j = 0; j < bricks[i].length; j++) {
                bricks[i][j] = null;
            }
        }

        assertTrue(game.victoire());
    }
}
