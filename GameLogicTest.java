package Project_Final;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameLogicTest {
    private final GameLogic g = new GameLogic();
    private int[][] testBoard;

    @Test
    public void testIsValidConfiguration(){
        //test normal size
        assertTrue(g.isValidConfiguration(5,19,19));
        //test oversize rows & columns
        assertFalse(g.isValidConfiguration(5, 30, 30));
        //test oversize rows
        assertFalse(g.isValidConfiguration(5, 30, 10));
        //test oversize columns
        assertFalse(g.isValidConfiguration(5, 10, 30));
        //test undersize rows & columns
        assertFalse(g.isValidConfiguration(5,3,3));
        //test undersize rows
        assertFalse(g.isValidConfiguration(5,3,15));
        //test undersize columns
        assertFalse(g.isValidConfiguration(5,15,3));
        //test zero size
        assertFalse(g.isValidConfiguration(5,0,0));
        //test out-of-bounds win requirement for both rows & columns
        assertFalse(g.isValidConfiguration(15, 10, 10));
        //test out-of-bounds win requirement for small rows
        assertFalse(g.isValidConfiguration(15, 10, 20));
        //test out-of-bounds win requirement for small columns
        assertFalse(g.isValidConfiguration(15, 20, 10));
        //test custom win requirement within size of board
        assertTrue(g.isValidConfiguration(15,20,20));

    }

    /*
    testBoard = new int[][]{
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

     */

    @Test
    public void testNumberInLine() {
        testBoard = new int[][]{
                {1, 0, 0, 0, 0, 0, 0, 0, 2, 2},
                {0, 1, 0, 0, 0, 0, 0, 0, 0, 2},
                {0, 0, 1, 0, 0, 0, 0, 0, 0, 2},
                {0, 0, 0, 1, 0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 1, 0},
                {0, 0, 2, 0, 0, 0, 0, 0, 1, 0},
                {0, 2, 0, 0, 0, 0, 0, 0, 1, 0},
                {2, 0, 0, 0, 0, 0, 0, 0, 1, 1}
        };

        //test zero
        assertEquals(10,g.numberInLine(testBoard,0,7,"south"));
        //test one
        assertEquals(1,g.numberInLine(testBoard,0,8,"south"));
        //test many
        assertEquals(5,g.numberInLine(testBoard,0,9,"south"));
        //test corner
        assertEquals(3,g.numberInLine(testBoard,7,2,"southwest"));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 1, 0, 1, 0, 0},
                {0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
                {0, 0, 1, 1, 1, 1, 1, 1, 1, 0},
                {0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
                {0, 0, 0, 1, 0, 1, 0, 1, 0, 0},
                {0, 0, 1, 0, 0, 1, 0, 0, 1, 0},
                {0, 0, 0, 0, 0, 1, 0, 0, 0, 1},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        //test all 8 directions
        assertEquals(4,g.numberInLine(testBoard,4,5,"north"));
        assertEquals(3,g.numberInLine(testBoard,4,5,"northwest"));
        assertEquals(4,g.numberInLine(testBoard,4,5,"west"));
        assertEquals(4,g.numberInLine(testBoard,4,5,"southwest"));
        assertEquals(5,g.numberInLine(testBoard,4,5,"south"));
        assertEquals(5,g.numberInLine(testBoard,4,5,"southeast"));
        assertEquals(4,g.numberInLine(testBoard,4,5,"east"));
        assertEquals(3,g.numberInLine(testBoard,4,5,"northeast"));
    }

    @Test
    public void isOpen() {
        testBoard = new int[][]{
                {0, 1, 2, 0, 1, 0, 0, 0, 0, 1},
                {0, 0, 2, 0, 2, 0, 0, 0, 1, 0},
                {0, 0, 2, 0, 2, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 2, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 2, 2, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 2, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 2, 0, 0},
                {0, 0, 1, 0, 0, 0, 0, 0, 1, 0},
                {0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                {1, 1, 1, 1, 1, 0, 0, 0, 0, 0}
        };

        //test zero
        assertFalse(g.isOpen(testBoard,0,0,"south"));
        //test west; test many
        assertFalse(g.isOpen(testBoard,9,4,"west"));
        //test one; test south
        assertTrue(g.isOpen(testBoard,0,1,"south"));
        //test board edge; test north
        assertFalse(g.isOpen(testBoard,2,2,"north"));
        //test different piece blocking; test southeast
        assertFalse(g.isOpen(testBoard,3,4,"southeast"));
        //test corner; test southwest
        assertFalse(g.isOpen(testBoard,7,2,"southwest"));
        //test northeast
        assertFalse(g.isOpen(testBoard,2,7,"northeast"));
        //test northwest
        assertTrue(g.isOpen(testBoard,6,7,"northwest"));
    }

    @Test
    public void testHasOverline() {
        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 1, 2, 0, 0, 0, 0},
                {0, 0, 2, 2, 2, 2, 2, 2, 2, 0},
                {0, 0, 0, 2, 0, 0, 0, 0, 0, 0},
                {0, 0, 2, 0, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 0, 0, 0, 0, 0},
                {2, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        //test 0
        assertTrue(g.hasOverline(testBoard,2,2,0));
        //test 1
        assertTrue(g.hasOverline(testBoard,4,4,1));
        //test many; test first
        assertTrue(g.hasOverline(testBoard,5,2,6));
        //test many; test middle
        assertTrue(g.hasOverline(testBoard,5,5,6));
        //test many; test last
        assertTrue(g.hasOverline(testBoard,5,8,6));
        //test corner
        assertTrue(g.hasOverline(testBoard,4,5,5));
    }

    @Test
    public void testExactConsecutiveTiles() {
        testBoard = new int[][]{
                {1, 2, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {2, 2, 2, 2, 2, 2, 2, 0, 0, 0}
        };
        //test 0
        assertFalse(g.hasExactConsecutiveTiles(testBoard,0,1,0));
        //test 1
        assertTrue(g.hasExactConsecutiveTiles(testBoard,0,1,1));
        //test many; test first
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,0,7));
        //test many; test middle
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,3,7));
        //test many; test last
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,6,7));
        //test corner
        assertTrue(g.hasExactConsecutiveTiles(testBoard,2,2,5));
    }

    @Test
    public void testFourFour() {
        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 1, 1, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 1, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 1, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 1, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        };
        //test first
        assertTrue(g.hasFourFour(testBoard,1,1,5));
        //test middle
        assertTrue(g.hasFourFour(testBoard,1,3,5));
        //test last
        assertTrue(g.hasFourFour(testBoard,1,4,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 0, 0},
                {0, 0, 1, 0, 1, 0},
                {0, 0, 0, 1, 0, 0},
                {0, 0, 1, 0, 1, 0},
                {0, 1, 0, 0, 0, 0},
        };

        //test diagonal
        assertTrue(g.hasFourFour(testBoard,3,3,5));

        testBoard = new int[][]{
                {1, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {2, 2, 2, 2, 2, 2},
        };

        //test zero
        assertFalse(g.hasFourFour(testBoard,0,0,0));
        //test one
        assertFalse(g.hasFourFour(testBoard,0,0,1));
        //test many
        assertTrue(g.hasFourFour(testBoard,5,5,7));
    }

    @Test
    public void testThreeThree() {
        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 1, 0, 0, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0}
        };

        //test first
        assertTrue(g.hasThreeThree(testBoard,1,1,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0}
        };

        //test middle
        assertTrue(g.hasThreeThree(testBoard,2,2,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 0, 0}
        };

        //test last
        assertTrue(g.hasThreeThree(testBoard,1,3,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 2, 2, 2, 0},
                {0, 2, 0, 0, 1},
                {0, 2, 0, 0, 1},
                {0, 1, 1, 1, 1}
        };

        //test corner
        assertFalse(g.hasThreeThree(testBoard,4,4,5));

        //test one piece blocking end
        assertFalse(g.hasThreeThree(testBoard,1,1,5));

        testBoard = new int[][]{
                {0, 1, 0, 0, 0},
                {1, 2, 2, 2, 1},
                {0, 2, 0, 0, 0},
                {0, 2, 0, 0, 0},
                {0, 1, 0, 0, 0}
        };

        //test every end being blocked
        assertFalse(g.hasThreeThree(testBoard,1,1,5));

        testBoard = new int[][]{
                {1, 0, 0, 0, 1},
                {0, 2, 0, 2, 0},
                {0, 0, 2, 0, 0},
                {0, 2, 0, 2, 0},
                {1, 0, 0, 0, 1}
        };

        //test every end being blocked & diagonal
        assertFalse(g.hasThreeThree(testBoard,2,2,5));


        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 2, 0},
                {0, 0, 2, 0, 2, 0, 0},
                {0, 1, 0, 2, 0, 0, 0},
                {0, 0, 2, 0, 2, 0, 0},
                {0, 2, 0, 0, 0, 2, 0},
                {0, 0, 0, 0, 0, 0, 0},
        };

        //test zero
        assertFalse(g.hasThreeThree(testBoard,3,1,0));

        //test one
        assertFalse(g.hasThreeThree(testBoard,3,1,1));

        //test many
        assertTrue(g.hasThreeThree(testBoard,3,3,7));
    }

}
