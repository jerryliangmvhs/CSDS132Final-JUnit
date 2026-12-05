package Project_Final;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GomokuTest {
    private final Gomoku g = new Gomoku();

    @Test
    public void testSwitchPlayer(){
        g.setWhiteTurn(true);

        //test switch to black
        g.switchPlayer();
        assertFalse(g.getIsWhiteTurn());

        //test switch back to white
        g.switchPlayer();
        assertTrue(g.getIsWhiteTurn());
    }

    @Test
    public void testSetWinRequirement(){
        g.setWinRequirement(0);
        assertEquals(0,g.getWinRequirement());

        g.setWinRequirement(1);
        assertEquals(1,g.getWinRequirement());

        g.setWinRequirement(5);
        assertEquals(5,g.getWinRequirement());
    }

    @Test
    public void testSetBoardWidth(){
        g.setBoardWidth(10);
        assertEquals(10,g.getBoardWidth());
    }

    @Test
    public void testSetBoardHeight(){
        g.setBoardHeight(15);
        assertEquals(15,g.getBoardWidth());
    }

    @Test
    public void testGetInternalPieces(){
        int[][] testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
        };

        g.setInternalPieces(testBoard);
        assertEquals(testBoard, g.getIntegerBoard());
    }

    @Test
    public void testSetGameEnded(){
        g.setGameEnded(false);
        assertFalse(g.getGameEnded());

        g.setGameEnded(true);
        assertTrue(g.getGameEnded());
    }
}
