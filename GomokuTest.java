package Project_Final;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Jerry Liang
 * GomokuTest class serves to test the basic mechanics of the game such as switching turns and obtaining game board data.
 */
public class GomokuTest {
    //Gomoku object allows us to test the non GUI methods from the Gomoku class
    private final Gomoku g = new Gomoku();

    //Tests 1-2: test switching the player
    @Test
    public void testSwitchPlayer(){
        g.setWhiteTurn(true);
        g.switchPlayer();

        //1: test switch to black, the status of white's turn should be false (now black's turn)
        assertFalse(g.getIsWhiteTurn());

        g.switchPlayer();
        //2: test switch back to white, the status of white's turn should be true (now white's turn)
        assertTrue(g.getIsWhiteTurn());
    }

    //Tests 3-5: test replacing and obtaining the amount in a line needed to win
    @Test
    public void testSetWinRequirement(){

        //3: Test setting the win requirement variable to 0, should return 0
        g.setWinRequirement(0);
        assertEquals(0,g.getWinRequirement());

        //4: Test setting the win requirement variable to 1, should return 1
        g.setWinRequirement(1);
        assertEquals(1,g.getWinRequirement());

        //5: Test many, should return the proper value (5 in this case)
        g.setWinRequirement(5);
        assertEquals(5,g.getWinRequirement());
    }

    //Test 6: setting board width
    @Test
    public void testSetBoardWidth(){
        g.setBoardWidth(10);
        //6: setting the board width to be 10 columns should return 10 columns as the width
        assertEquals(10,g.getBoardWidth());
    }

    //Test 7: setting board height
    @Test
    public void testSetBoardHeight(){
        g.setBoardHeight(15);
        //7: setting the board height to be 15 rows should return 15 as the height.
        assertEquals(15,g.getBoardHeight());
    }

    //Test 8: making and setting the board
    @Test
    public void testSetIntegerBoard(){
        int[][] testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0},
        };

        g.setIntegerBoard(testBoard);
        //8: setting an empty 5x5 board should return an empty 5x5 board
        assertEquals(testBoard, g.getIntegerBoard());
    }

    //Tests 9-10: Test updating the status of the game
    @Test
    public void testSetGameEnded(){
        g.setGameEnded(false);
        //9: setting the status of the game to be not ended should return false
        assertFalse(g.getGameEnded());

        //10: setting the status of the game to be ended should return true
        g.setGameEnded(true);
        assertTrue(g.getGameEnded());
    }
}
