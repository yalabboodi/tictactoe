//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Board board = new Board();
    System.out.println("Welcome to Tic-Tac-Toe!");
    boolean playing = true;
    String currentPlayer = "X";

    while(playing) {
      board.display();
      System.out.println("Player " + currentPlayer + ", What is your move?");
      String input = scanner.nextLine().trim();
      if (!board.isValidMove(input)) {
        System.out.println("That is not a valid move! Try again.");
      } else {
        int move = Integer.parseInt(input);
        board.makeMove(move, currentPlayer);
        if (board.checkWin(currentPlayer)) {
          board.display();
          System.out.println("Player " + currentPlayer + " wins!");
          boolean validResponse = false;

          while(!validResponse) {
            System.out.println("Would you like to play again (yes/no)?");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("yes")) {
              board.reset();
              currentPlayer = "X";
              validResponse = true;
            } else if (response.equals("no")) {
              System.out.println("Goodbye!");
              playing = false;
              validResponse = true;
            } else {
              System.out.println("That is not a valid entry!");
            }
          }
        } else if (board.isFull()) {
          board.display();
          System.out.println("It's a draw!");
          boolean validResponse = false;

          while(!validResponse) {
            System.out.println("Would you like to play again (yes/no)?");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("yes")) {
              board.reset();
              currentPlayer = "X";
              validResponse = true;
            } else if (response.equals("no")) {
              System.out.println("Goodbye!");
              playing = false;
              validResponse = true;
            } else {
              System.out.println("That is not a valid entry!");
            }
          }
        } else {
          currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        }
      }
    }

    scanner.close();
  }
}
