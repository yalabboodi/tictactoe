//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package org.example;

public class Board {
    private String[] cells = new String[9];

    public Board() {
        this.reset();
    }

    public void reset() {
        for(int i = 0; i < 9; ++i) {
            this.cells[i] = String.valueOf(i + 1);
        }

    }

    public String getCell(int index) {
        return this.cells[index];
    }

    public boolean makeMove(int position, String mark) {
        if (position >= 1 && position <= 9) {
            int index = position - 1;
            if (!this.cells[index].equals("X") && !this.cells[index].equals("O")) {
                this.cells[index] = mark;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public boolean isValidMove(String input) {
        if (input != null && !input.isEmpty()) {
            int move;
            try {
                move = Integer.parseInt(input);
            } catch (NumberFormatException var4) {
                return false;
            }

            if (move >= 1 && move <= 9) {
                return !this.cells[move - 1].equals("X") && !this.cells[move - 1].equals("O");
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public boolean checkWin(String mark) {
        int[][] winConditions = new int[][]{{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}};

        for(int[] condition : winConditions) {
            if (this.cells[condition[0]].equals(mark) && this.cells[condition[1]].equals(mark) && this.cells[condition[2]].equals(mark)) {
                return true;
            }
        }

        return false;
    }

    public boolean isFull() {
        for(String cell : this.cells) {
            if (!cell.equals("X") && !cell.equals("O")) {
                return false;
            }
        }

        return true;
    }

    public void display() {
        String var10001 = this.cells[0];
        System.out.println("   " + var10001 + "  |  " + this.cells[1] + "  |  " + this.cells[2]);
        System.out.println("  -----+-----+-----");
        var10001 = this.cells[3];
        System.out.println("   " + var10001 + "  |  " + this.cells[4] + "  |  " + this.cells[5]);
        System.out.println("  -----+-----+-----");
        var10001 = this.cells[6];
        System.out.println("   " + var10001 + "  |  " + this.cells[7] + "  |  " + this.cells[8]);
    }
}
