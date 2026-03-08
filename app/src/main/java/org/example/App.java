package org.example;

import java.util.Scanner;

public class App {
  private static final Scanner scanner = new Scanner(System.in);
  private static final Board board = new Board();
  private static String currentPlayer = "X";

  public static void main(String[] args) {
    System.out.println("Welcome to Tic-Tac-Toe!");
    boolean playing = true;

    while (playing) {
      board.display();
      playing = takeTurn();
    }

    scanner.close();
  }

  private static boolean takeTurn() {
    System.out.println("Player " + currentPlayer + ", What is your move?");
    String input = scanner.nextLine().trim();

    if (!board.isValidMove(input)) {
      System.out.println("That is not a valid move! Try again.");
      return true;
    }

    int move = Integer.parseInt(input);
    board.makeMove(move, currentPlayer);

    if (board.checkWin(currentPlayer)) {
      board.display();
      System.out.println("Player " + currentPlayer + " wins!");
      return promptPlayAgain();
    } else if (board.isFull()) {
      board.display();
      System.out.println("It's a draw!");
      return promptPlayAgain();
    } else {
      switchPlayer();
      return true;
    }
  }

  private static boolean promptPlayAgain() {
    while (true) {
      System.out.println("Would you like to play again (yes/no)?");
      String response = scanner.nextLine().trim().toLowerCase();

      if (response.equals("yes")) {
        board.reset();
        currentPlayer = "X";
        return true;
      } else if (response.equals("no")) {
        System.out.println("Goodbye!");
        return false;
      } else {
        System.out.println("That is not a valid entry!");
      }
    }
  }

  private static void switchPlayer() {
    currentPlayer = currentPlayer.equals("X") ? "O" : "X";
  }
}
