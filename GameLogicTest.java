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

    //Tests 1-12: testing board setup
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

    //Tests 13-24: testing number of matching numbers in a direction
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
        //15. Test many, given more than 1 of the same number are in a line, it should return that equivalent number in a line. In this case, should return 5 as there are 5 of the same number in the south direction
        assertEquals(5,g.numberInLine(testBoard,0,9,"south"));
        //16. test corner, should return the proper number of matching numbers in a line without an out of bounds error.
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

    //Tests 25-46: testing an empty space at the end of a line of matching pieces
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
        //26: test one, nothing else blocking that number in the given direction should return true.
        assertTrue(g.isOpen(testBoard,0,1,"south"));
        //27: test many, should return false as the board edge is blocking the line of same numbers in the left direction, otherwise would return true
        assertFalse(g.isOpen(testBoard,9,4,"west"));
        //28: test board edge, should return false as the board edge is blocking the line of same numbers in the upward direction
        assertFalse(g.isOpen(testBoard,2,2,"north"));
        //29: test corner, should return false as the corner blocks the line of same numbers from that spot, without an out-of-bounds error happening.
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

        //31: test open north, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"north"));
        //32: test open northwest, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"northwest"));
        //33: test open west, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"west"));
        //34: test open southwest, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"southwest"));
        //35: test open south, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"south"));
        //36: test open southeast, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"southeast"));
        //37: test open east, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"east"));
        //38: test open northeast, should return true as there is an empty spot at the end of the line
        assertTrue(g.isOpen(testBoard,2,2,"northeast"));

        testBoard = new int[][]{
                {2, 2, 2, 2, 2},
                {2, 1, 1, 1, 2},
                {2, 1, 1, 1, 2},
                {2, 1, 1, 1, 2},
                {2, 2, 2, 2, 2},
        };

        //39: test closed north, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"north"));
        //40: test closed northwest, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"northwest"));
        //41: test closed west, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"west"));
        //42: test closed southwest, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"southwest"));
        //43: test closed south, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"south"));
        //44: test closed southeast, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"southeast"));
        //45: test closed east, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"east"));
        //46: test closed northeast, should return false as there is a differing piece at the end of the line
        assertFalse(g.isOpen(testBoard,2,2,"northeast"));

    }

    //Tests 47-55: testing piece placements that yield a win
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
        //47: test 0, should return false because an empty spot does not contribute to a winning requirement
        assertFalse(g.hasExactConsecutiveTiles(testBoard,0,2,5));
        //48: test 1, should return false because one in a line is less than 5 in a line
        assertFalse(g.hasExactConsecutiveTiles(testBoard,0,1,5));
        //49: test many & exact, should return true if a given index is in a group of 5 in a line is equal to 5 in a line needed to win.
        assertTrue(g.hasExactConsecutiveTiles(testBoard,0,0,5));
        //50: test first, should return true because a piece played at the start of a winning amount in a line should count 
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,0,7));
        //51: test middle, should return true because a piece played in the middle of a winning amount in a line should count
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,3,7));
        //52: test last, should return true because a piece played at the end of a winning amount in a line should count
        assertTrue(g.hasExactConsecutiveTiles(testBoard,9,6,7));
        //53: test corner, should return true because a piece played that yields a winning amount in a line at a corner should count.
        assertTrue(g.hasExactConsecutiveTiles(testBoard,2,2,5));
        //54: test overline, should return false because this move yields 7 in a row, when 5 in a row is needed to win, and 7 exceeds 5.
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

        //55: test overline and 5 in a row in the same intersection, should return true because the win is prioritized when both happen in the same move
        assertTrue(g.hasExactConsecutiveTiles(testBoard,4,4,5));
    }

    //Tests 56-63, testing piece placements that yield at least two groups of one less than the amount needed to win.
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
        //56: test first, should return true because two groups of four where the played piece intersect at the start of each group should count.
        assertTrue(g.hasFourFour(testBoard,1,1,5));
        //57: test middle, should return true because two groups of four where the played piece intersect at the middle should count
        assertTrue(g.hasFourFour(testBoard,1,3,5));
        //58: test last, should return true because two groups of four where the played piece intersect at the end of the group should count.
        assertTrue(g.hasFourFour(testBoard,1,4,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0, 0},
                {0, 1, 0, 0, 0, 0},
                {0, 0, 1, 0, 1, 0},
                {0, 0, 0, 1, 0, 0},
                {0, 0, 1, 0, 1, 0},
                {0, 1, 0, 0, 0, 0},
        };

        //59: test diagonal, a piece played in the intersection that results in two diagonal groups of four should count
        assertTrue(g.hasFourFour(testBoard,3,3,5));

        testBoard = new int[][]{
                {1, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 2},
                {2, 2, 2, 2, 2, 2},
        };

        //60: test zero, should return false because this requires two groups of -1 pieces in a row, which is not possible.
        assertFalse(g.hasFourFour(testBoard,0,0,0));
        //61: test one, should return false because this requires two groups of 0 pieces in a row, which is unreasonable
        assertFalse(g.hasFourFour(testBoard,0,0,1));
        //62: test many, should return true because there are two groups of two less than the amount needed to win, which in this case is two groups of 6.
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

        //63: test intersection with 5 in a row, should return true because a piece played that creates a four and a five in a row should not count as a four four
        assertFalse(g.hasFourFour(testBoard,4,4,5));
    }

    //Tests 64-74: testing piece placements that yield at least two open groups of two less than the amount needed to win.
    @Test
    public void testThreeThree() {
        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 1, 0, 0, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0}
        };

        //64: test first, should return true as a piece played at the intersection of the start of two groups of three should count
        assertTrue(g.hasThreeThree(testBoard,1,1,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0}
        };

        //65: test middle, should return true as a piece played at the intersection of the middle of the group of three should count (T shape)
        assertTrue(g.hasThreeThree(testBoard,2,2,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 0, 0}
        };

        //66: test last, should return true as the piece played at the intersection of the end of the group of three should count.
        assertTrue(g.hasThreeThree(testBoard,1,3,5));

        testBoard = new int[][]{
                {0, 0, 0, 0, 0},
                {0, 2, 2, 2, 0},
                {0, 2, 0, 0, 1},
                {0, 2, 0, 0, 1},
                {0, 1, 1, 1, 1}
        };

        //67: test corner, should return false because the corner is blocking the ends of the groups (three-three requires both groups to be open-ended)
        assertFalse(g.hasThreeThree(testBoard,4,4,5));

        //68: test one piece blocking end, should return false because another piece is blocking one or more of the ends of at least a group of three.
        assertFalse(g.hasThreeThree(testBoard,1,1,5));

        testBoard = new int[][]{
                {0, 1, 0, 0, 0},
                {1, 2, 2, 2, 1},
                {0, 2, 0, 0, 0},
                {0, 2, 0, 0, 0},
                {0, 1, 0, 0, 0}
        };

        //69: test every end being blocked, should return false because both ends of the groups of three are blocked.
        assertFalse(g.hasThreeThree(testBoard,1,1,5));

        testBoard = new int[][]{
                {1, 0, 0, 0, 1},
                {0, 2, 0, 2, 0},
                {0, 0, 2, 0, 0},
                {0, 2, 0, 2, 0},
                {1, 0, 0, 0, 1}
        };

        //70: test every end being blocked & diagonal, should return false because both ends of the groups of three are blocked.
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

        //71: test zero, should obviously return false because 2 less than the amount to win is -2, and two open groups of -2 is not a thing
        assertFalse(g.hasThreeThree(testBoard,3,1,0));

        //72: test one, should obviously return false because 2 less than the amount to win is -1, and two open groups of -1 is not a thing.
        assertFalse(g.hasThreeThree(testBoard,3,1,1));

        //73: test many, should return true, the played piece creates two open groups of 5, which is 2 less than 7 (amount needed to win)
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

        //74: test winning intersection, should return false, as this creates 4 groups of 3, but they are closed ended.
        assertFalse(g.hasThreeThree(testBoard,3,3,5));
    }

}
