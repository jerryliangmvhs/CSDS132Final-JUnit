package Project_Final;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameLogicTest {
    private final GameLogic g = new GameLogic();
    private int[][] testboard;

    /*
    testboard = new int[][]{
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
        testboard = new int[][]{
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
        assertEquals(10,g.numberInLine(testboard,0,7,"south"));
        //test one
        assertEquals(1,g.numberInLine(testboard,0,8,"south"));
        //test many
        assertEquals(5,g.numberInLine(testboard,0,9,"south"));
        //test corner
        assertEquals(3,g.numberInLine(testboard,7,2,"southwest"));

        testboard = new int[][]{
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
        assertEquals(4,g.numberInLine(testboard,4,5,"north"));
        assertEquals(3,g.numberInLine(testboard,4,5,"northwest"));
        assertEquals(4,g.numberInLine(testboard,4,5,"west"));
        assertEquals(4,g.numberInLine(testboard,4,5,"southwest"));
        assertEquals(5,g.numberInLine(testboard,4,5,"south"));
        assertEquals(5,g.numberInLine(testboard,4,5,"southeast"));
        assertEquals(4,g.numberInLine(testboard,4,5,"east"));
        assertEquals(3,g.numberInLine(testboard,4,5,"northeast"));
    }

    @Test
    public void isOpen() {
        testboard = new int[][]{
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
        assertFalse(g.isOpen(testboard,0,0,"south"));
        //test west; test many
        assertFalse(g.isOpen(testboard,9,4,"west"));
        //test one; test south
        assertTrue(g.isOpen(testboard,0,1,"south"));
        //test board edge; test north
        assertFalse(g.isOpen(testboard,2,2,"north"));
        //test different piece blocking; test southeast
        assertFalse(g.isOpen(testboard,3,4,"southeast"));
        //test corner; test southwest
        assertFalse(g.isOpen(testboard,7,2,"southwest"));
        //test northeast
        assertFalse(g.isOpen(testboard,2,7,"northeast"));
        //test northwest
        assertTrue(g.isOpen(testboard,6,7,"northwest"));
    }

    @Test
    public void testHasOverline() {
        testboard = new int[][]{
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
        assertTrue(g.hasOverline(testboard,2,2,0));
        //test 1
        assertTrue(g.hasOverline(testboard,4,4,1));
        //test many; test first
        assertTrue(g.hasOverline(testboard,5,2,6));
        //test many; test middle
        assertTrue(g.hasOverline(testboard,5,5,6));
        //test many; test last
        assertTrue(g.hasOverline(testboard,5,8,6));
        //test corner
        assertTrue(g.hasOverline(testboard,4,5,5));
    }

    @Test
    public void testExactConsecutiveTiles() {
        testboard = new int[][]{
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
        assertFalse(g.hasExactConsecutiveTiles(testboard,0,1,0));
        //test 1
        assertTrue(g.hasExactConsecutiveTiles(testboard,0,1,1));
        //test many; test first
        assertTrue(g.hasExactConsecutiveTiles(testboard,9,0,7));
        //test many; test middle
        assertTrue(g.hasExactConsecutiveTiles(testboard,9,3,7));
        //test many; test last
        assertTrue(g.hasExactConsecutiveTiles(testboard,9,6,7));
        //test corner
        assertTrue(g.hasExactConsecutiveTiles(testboard,2,2,5));
    }

    @Test
    public void testFourFour() {
        testboard = new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 1, 1, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 1, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 1, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 1, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        };
        //test first
        assertTrue(g.hasFourFour(testboard,1,1,5));
        //test middle
        assertTrue(g.hasFourFour(testboard,1,3,5));
        //test last
        assertTrue(g.hasFourFour(testboard,1,4,5));

        testboard = new int[][]{
                {0, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 0, 0},
                {0, 0, 1, 0, 1, 0},
                {0, 0, 0, 1, 0, 0},
                {0, 0, 1, 0, 1, 0},
                {0, 1, 0, 0, 0, 0},
        };

        //test diagonal
        assertTrue(g.hasFourFour(testboard,3,3,5));

        testboard = new int[][]{
                {1, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {2, 2, 2, 2, 2, 2},
        };

        //test zero
        assertFalse(g.hasFourFour(testboard,0,0,0));
        //test one
        assertFalse(g.hasFourFour(testboard,0,0,1));
        //test many
        assertTrue(g.hasFourFour(testboard,5,5,7));
    }

    @Test
    public void testThreeThree() {
        testboard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 1, 0, 0, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0}
        };

        //test first
        assertTrue(g.hasThreeThree(testboard,1,1,5));

        testboard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0}
        };

        //test middle
        assertTrue(g.hasThreeThree(testboard,2,2,5));

        testboard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 0, 0}
        };

        //test last
        assertTrue(g.hasThreeThree(testboard,1,3,5));

        testboard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 2, 2, 2, 0},
                {0, 2, 0, 0, 1},
                {0, 2, 0, 0, 1},
                {0, 1, 1, 1, 1}
        };

        //test corner
        assertFalse(g.hasThreeThree(testboard,4,4,5));

        //test one piece blocking end
        assertFalse(g.hasThreeThree(testboard,1,1,5));

        testboard = new int[][]{
                {0, 1, 0, 0, 0},
                {1, 2, 2, 2, 1},
                {0, 2, 0, 0, 0},
                {0, 2, 0, 0, 0},
                {0, 1, 0, 0, 0}
        };

        //test every end being blocked
        assertFalse(g.hasThreeThree(testboard,1,1,5));

        testboard = new int[][]{
                {1, 0, 0, 0, 1},
                {0, 2, 0, 2, 0},
                {0, 0, 2, 0, 0},
                {0, 2, 0, 2, 0},
                {1, 0, 0, 0, 1}
        };

        //test every end being blocked & diagonal
        assertFalse(g.hasThreeThree(testboard,2,2,5));


        testboard = new int[][]{
                {0, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 2, 0},
                {0, 0, 2, 0, 2, 0, 0},
                {0, 1, 0, 2, 0, 0, 0},
                {0, 0, 2, 0, 2, 0, 0},
                {0, 2, 0, 0, 0, 2, 0},
                {0, 0, 0, 0, 0, 0, 0},
        };

        //test zero
        assertFalse(g.hasThreeThree(testboard,3,1,0));

        //test one
        assertFalse(g.hasThreeThree(testboard,3,1,1));

        //test many
        assertTrue(g.hasThreeThree(testboard,3,3,7));
    }
}
