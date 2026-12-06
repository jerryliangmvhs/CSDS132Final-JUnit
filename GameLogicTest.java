package Project_Final;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Jerry Liang
 * GameLogicTest class serves as a class to test the logic of the game and its different cases.
 * Additionally, this class will test the validity of the game configuration from custom rows, columns, and amount needed in a straight line to win.
 */
public class GameLogicTest {
    //GameLogic object allows us to use the methods from the game logic class to test the methods in that class
    private final GameLogic g = new GameLogic();
    //testBoard is the 2D integer array representation of the board, saving work from testing the Java FX Buttons directly.
    //a 0 in the board represents an empty space, a 1 in the board represents a black piece, and a 2 in the board represents a white piece.
    private int[][] testBoard;

    //Tests 1-12
    @Test
    public void testIsValidConfiguration(){
        //1: test default size of 19 x 19 with 5 in a line needed to win, should be deemed reasonable and return true
        assertTrue(g.isValidConfiguration(5,19,19));
        //2: test oversize rows & columns with 5 in a line needed to win, should return false because the board is too large (exceeds 25 rows or columns).
        assertFalse(g.isValidConfiguration(5, 30, 30));
        //3: test oversize rows with 5 in a line needed to win, should return false because the board is too tall (exceeds 25 rows)
        assertFalse(g.isValidConfiguration(5, 30, 10));
        //4: test oversize columns with 5 in a line needed to win, should return false because the board is too wide (exceeds 25 columns)
        assertFalse(g.isValidConfiguration(5, 10, 30));
        //5: test undersize rows & columns with 5 in a line needed to win, should return false because the board is too small to make the amount needed in a line.
        assertFalse(g.isValidConfiguration(5,3,3));
        //6: test undersize rows with 5 in a line needed to win, should return false because the board is vertically too narrow to make a vertical win
        assertFalse(g.isValidConfiguration(5,3,15));
        //7: test undersize columns with 5 in a line needed to win, should return false because the board is horizontally too narrow to make a horizontal win
        assertFalse(g.isValidConfiguration(5,15,3));
        //8: test zero size with 5 in a line needed to win, this should obviously return false because a non-existent board is unplayable
        assertFalse(g.isValidConfiguration(5,0,0));
        //9: test out-of-bounds win requirement for both rows & columns, should return false because the amount in a line needed to win exceeds the board size
        assertFalse(g.isValidConfiguration(15, 10, 10));
        //10: test out-of-bounds win requirement for small rows, should return false because number of rows are less than the win requirement, making a vertical win impossible.
        assertFalse(g.isValidConfiguration(15, 10, 20));
        //11: test out-of-bounds win requirement for small columns, should return false because number of columns are less than the win requirement, making a horizontal win impossible.
        assertFalse(g.isValidConfiguration(15, 20, 10));
        //12: test custom win requirement within size of board, should return true because the board size is within the 5-25 range, and the win requirement is less than the board size.
        assertTrue(g.isValidConfiguration(15,20,20));

    }

    //Tests 13-24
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

        //13. test zero: should return 0 as empty spots do not count
        assertEquals(0,g.numberInLine(testBoard,0,7,"south"));
        //14. test one, should return 1 as that played piece is the only one in a straight line in its direction (south)
        assertEquals(1,g.numberInLine(testBoard,0,8,"south"));
        //15. test many, should return 5 as there are 5 of the same number in the south direction
        assertEquals(5,g.numberInLine(testBoard,0,9,"south"));
        //16. test corner, should return 3, and also no bounds error, because there are 3 of the same number in the southwest corner direction.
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
        //Tests 17-24 share a board and test a number piece where there are numbers extending from all directions from that piece

        //17. test north, should return 4, as there are 4 matching numbers extending upwards from that spot.
        assertEquals(4,g.numberInLine(testBoard,4,5,"north"));
        //18. test northwest, should return 3, as there are 3 matching numbers extending diagonally up and left from that spot.
        assertEquals(3,g.numberInLine(testBoard,4,5,"northwest"));
        //19. test west, should return 4, as there are 4 matching numbers extending to the left from that spot.
        assertEquals(4,g.numberInLine(testBoard,4,5,"west"));
        //20. test southwest, should return 4, as there are 4 matching numbers extending diagonally down and left from that spot.
        assertEquals(4,g.numberInLine(testBoard,4,5,"southwest"));
        //21: test south, should return 5, as there are 5 matching numbers extending down from that spot.
        assertEquals(5,g.numberInLine(testBoard,4,5,"south"));
        //22: test southeast, should return 5, as there are 5 matching numbers extending diagonally down and right from that spot.
        assertEquals(5,g.numberInLine(testBoard,4,5,"southeast"));
        //23: test east, should return 4, as there are 4 matching numbers extending to the right from that spot.
        assertEquals(4,g.numberInLine(testBoard,4,5,"east"));
        //24: test northeast, should return 3, as there are 3 matching numbers extending diagonally up and right from that spot.
        assertEquals(3,g.numberInLine(testBoard,4,5,"northeast"));
    }

    //Tests 25-46
    @Test
    public void testIsOpen() {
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

        //25: test zero, should return false as 0 represents empty, not a played piece
        assertFalse(g.isOpen(testBoard,0,0,"south"));
        //26: test one, should return true as there is no nonzero number blocking that number in the downward direction
        assertTrue(g.isOpen(testBoard,0,1,"south"));
        //27: test many, should return false as the board edge is blocking the line of same numbers in the left direction
        assertFalse(g.isOpen(testBoard,9,4,"west"));
        //28: test board edge, should return false as the board edge is blocking the line of same numbers in the upward direction
        assertFalse(g.isOpen(testBoard,2,2,"north"));
        //29: test corner, should return false as the corner blocks the line of same numbers from that spot, without an out-of-bounds error occuring.
        assertFalse(g.isOpen(testBoard,7,2,"southwest"));
        //30: test specifying an empty direction, should return false as no direction is specified, without crashing the program
        assertFalse(g.isOpen(testBoard,7,2,""));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 1, 1, 1, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 0, 0, 0},
        };

        //31. test open north, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"north"));
        //32. test open northwest, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"northwest"));
        //33. test open west, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"west"));
        //34. test open southwest, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"southwest"));
        //35. test open south, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"south"));
        //36. test open southeast, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"southeast"));
        //37. test open east, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"east"));
        //38. test open northeast, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"northeast"));

        testBoard = new int[][]{
                {2, 2, 2, 2, 2},
                {2, 1, 1, 1, 2},
                {2, 1, 1, 1, 2},
                {2, 1, 1, 1, 2},
                {2, 2, 2, 2, 2},
        };

        //39. test closed north, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"north"));
        //40. test closed northwest, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"northwest"));
        //41. test closed west, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"west"));
        //42. test closed southwest, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"southwest"));
        //43. test closed south, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"south"));
        //44. test closed southeast, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"southeast"));
        //45. test closed east, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"east"));
        //46. test closed northeast, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"northeast"));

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
        assertFalse(g.hasExactConsecutiveTiles(testBoard,0,2,5));
        //test 1
        assertFalse(g.hasExactConsecutiveTiles(testBoard,0,1,5));
        //test many
        assertTrue(g.hasExactConsecutiveTiles(testBoard,0,0,5));
        //test first
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,0,7));
        //test middle
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,3,7));
        //test last
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,6,7));
        //test corner
        assertTrue(g.hasExactConsecutiveTiles(testBoard,2,2,5));
        //test overline which cancels the win
        assertFalse(g.hasExactConsecutiveTiles(testBoard,9,1,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 1, 0, 0, 0, 1, 0, 0, 0, 0},
                {0, 0, 1, 0, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0, 0, 0, 0},
                {0, 0, 1, 0, 1, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 0, 1, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},

        };

        //test overline and 5 in a row in the same intersection
        assertTrue(g.hasExactConsecutiveTiles(testBoard,4,4,5));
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

        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 1, 0},
                {0, 0, 0, 0, 1, 0},
                {0, 0, 0, 0, 1, 0},
                {0, 1, 1, 1, 1, 0},
                {0, 0, 0, 0, 1, 0},
                {0, 0, 0, 0, 0, 0},
        };

        //test intersection with 5 in a row
        assertFalse(g.hasFourFour(testBoard,4,4,5));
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

        testBoard = new int[][] {
                {0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0},
                {0, 1, 1, 1, 1, 1, 0},
                {0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0}
        };

        //test winning intersection
        assertFalse(g.hasThreeThree(testBoard,3,3,5));
    }

}
