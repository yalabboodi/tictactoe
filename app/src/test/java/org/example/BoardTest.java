//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoardTest {
    Board board;

    @BeforeEach
    void setUp() {
        this.board = new Board();
    }

    @Test
    void boardInitializesWithNumbers() {
        for(int i = 0; i < 9; ++i) {
            Assertions.assertEquals(String.valueOf(i + 1), this.board.getCell(i));
        }

    }

    @Test
    void makeMoveUpdatesBoardCell() {
        this.board.makeMove(1, "X");
        Assertions.assertEquals("X", this.board.getCell(0));
        this.board.makeMove(5, "O");
        Assertions.assertEquals("O", this.board.getCell(4));
    }

    @Test
    void makeMoveReturnsFalseForOccupiedCell() {
        this.board.makeMove(1, "X");
        Assertions.assertFalse(this.board.makeMove(1, "O"));
    }

    @Test
    void makeMoveReturnsFalseForOutOfRange() {
        Assertions.assertFalse(this.board.makeMove(0, "X"));
        Assertions.assertFalse(this.board.makeMove(10, "X"));
    }

    @Test
    void isValidMoveAcceptsOpenCell() {
        Assertions.assertTrue(this.board.isValidMove("1"));
        Assertions.assertTrue(this.board.isValidMove("5"));
        Assertions.assertTrue(this.board.isValidMove("9"));
    }

    @Test
    void isValidMoveRejectsOccupiedCell() {
        this.board.makeMove(1, "X");
        Assertions.assertFalse(this.board.isValidMove("1"));
        this.board.makeMove(5, "O");
        Assertions.assertFalse(this.board.isValidMove("5"));
    }

    @Test
    void isValidMoveRejectsNonInteger() {
        Assertions.assertFalse(this.board.isValidMove("abc"));
        Assertions.assertFalse(this.board.isValidMove("1.5"));
        Assertions.assertFalse(this.board.isValidMove("!@#"));
    }

    @Test
    void isValidMoveRejectsOutOfRange() {
        Assertions.assertFalse(this.board.isValidMove("0"));
        Assertions.assertFalse(this.board.isValidMove("10"));
        Assertions.assertFalse(this.board.isValidMove("-1"));
    }

    @Test
    void isValidMoveRejectsEmptyAndWhitespace() {
        Assertions.assertFalse(this.board.isValidMove(""));
        Assertions.assertFalse(this.board.isValidMove("   "));
        Assertions.assertFalse(this.board.isValidMove((String)null));
    }

    @Test
    void checkWinDetectsHorizontalWin() {
        this.board.makeMove(1, "X");
        this.board.makeMove(2, "X");
        this.board.makeMove(3, "X");
        Assertions.assertTrue(this.board.checkWin("X"));
    }

    @Test
    void checkWinDetectsMiddleRowWin() {
        this.board.makeMove(4, "O");
        this.board.makeMove(5, "O");
        this.board.makeMove(6, "O");
        Assertions.assertTrue(this.board.checkWin("O"));
    }

    @Test
    void checkWinDetectsBottomRowWin() {
        this.board.makeMove(7, "X");
        this.board.makeMove(8, "X");
        this.board.makeMove(9, "X");
        Assertions.assertTrue(this.board.checkWin("X"));
    }

    @Test
    void checkWinDetectsVerticalWin() {
        this.board.makeMove(1, "X");
        this.board.makeMove(4, "X");
        this.board.makeMove(7, "X");
        Assertions.assertTrue(this.board.checkWin("X"));
    }

    @Test
    void checkWinDetectsMiddleColumnWin() {
        this.board.makeMove(2, "O");
        this.board.makeMove(5, "O");
        this.board.makeMove(8, "O");
        Assertions.assertTrue(this.board.checkWin("O"));
    }

    @Test
    void checkWinDetectsRightColumnWin() {
        this.board.makeMove(3, "X");
        this.board.makeMove(6, "X");
        this.board.makeMove(9, "X");
        Assertions.assertTrue(this.board.checkWin("X"));
    }

    @Test
    void checkWinDetectsDiagonalWin() {
        this.board.makeMove(1, "X");
        this.board.makeMove(5, "X");
        this.board.makeMove(9, "X");
        Assertions.assertTrue(this.board.checkWin("X"));
    }

    @Test
    void checkWinDetectsAntiDiagonalWin() {
        this.board.makeMove(3, "O");
        this.board.makeMove(5, "O");
        this.board.makeMove(7, "O");
        Assertions.assertTrue(this.board.checkWin("O"));
    }

    @Test
    void checkWinReturnsFalseWhenNoWin() {
        this.board.makeMove(1, "X");
        this.board.makeMove(2, "O");
        this.board.makeMove(3, "X");
        Assertions.assertFalse(this.board.checkWin("X"));
        Assertions.assertFalse(this.board.checkWin("O"));
    }

    @Test
    void isFullReturnsTrueWhenFull() {
        this.board.makeMove(1, "X");
        this.board.makeMove(2, "O");
        this.board.makeMove(3, "X");
        this.board.makeMove(4, "X");
        this.board.makeMove(5, "O");
        this.board.makeMove(6, "O");
        this.board.makeMove(7, "O");
        this.board.makeMove(8, "X");
        this.board.makeMove(9, "X");
        Assertions.assertTrue(this.board.isFull());
    }

    @Test
    void isFullReturnsFalseWhenNotFull() {
        Assertions.assertFalse(this.board.isFull());
        this.board.makeMove(1, "X");
        Assertions.assertFalse(this.board.isFull());
    }

    @Test
    void drawDetection() {
        this.board.makeMove(1, "X");
        this.board.makeMove(2, "O");
        this.board.makeMove(3, "X");
        this.board.makeMove(4, "X");
        this.board.makeMove(5, "O");
        this.board.makeMove(6, "O");
        this.board.makeMove(7, "O");
        this.board.makeMove(8, "X");
        this.board.makeMove(9, "X");
        Assertions.assertTrue(this.board.isFull());
        Assertions.assertFalse(this.board.checkWin("X"));
        Assertions.assertFalse(this.board.checkWin("O"));
    }

    @Test
    void resetClearsAllCells() {
        this.board.makeMove(1, "X");
        this.board.makeMove(5, "O");
        this.board.makeMove(9, "X");
        this.board.reset();

        for(int i = 0; i < 9; ++i) {
            Assertions.assertEquals(String.valueOf(i + 1), this.board.getCell(i));
        }

    }
}
