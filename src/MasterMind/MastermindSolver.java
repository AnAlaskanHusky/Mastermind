package MasterMind;

import MasterMindMath.*; 
import java.util.Scanner;

public class MastermindSolver {
	private static void boardCheck(LibraryOfPossibilities data, int numOfColors) {
		int sum; 
		for (int i = 0; i < data.getBoard().length; i++) {
			System.out.println();
			sum = 0; 
			for (int j = 0; j < data.getBoard()[0].length; j++) {
				System.out.print(" " + (data.getBoard()[i][j]  - 1) );
				sum = sum + (data.getBoard()[i][j] - 1)*
						(int) Math.pow(numOfColors,data.getBoard()[0].length-j-1);
			}
			System.out.print(" | " + sum); 
		}
	}
	
	private static void genericBoardCheck(int[][] board, int numOfColors) {
		int sum; 
		for (int i = 0; i < board.length; i++) {
			System.out.println();
			sum = 0; 
			for (int j = 0; j < board[0].length; j++) {
				System.out.print(" " + board[i][j]);
				sum = sum + board[i][j]*
						(int) Math.pow(numOfColors,board[0].length-j-1);
			}
			System.out.print(" | " + sum); 
		}
	}
	
	public static void main(String[] args) {
		LibraryOfPossibilities data = new LibraryOfPossibilities();
		
		Scanner boardInfo = new Scanner(System.in);  // Create a Scanner object
		System.out.println(" ");
	    System.out.println("Enter Number of Board Slots: ");
		
		int boardSize = boardInfo.nextInt(); 
		
	    System.out.println("Enter Number of Colors: ");
		int numOfColors = boardInfo.nextInt();
		
		/*
		int numberBase = 6; 
		int number = (int) (2015538*Math.random()); 
		int[] vector = MasterMindMath.BaseChange.changeBase(numberBase, boardSize, number);
		vector = MasterMindMath.BaseChange.changeBaseInput(numberBase, boardSize, number, vector); 
		int number2 = MasterMindMath.BaseChange.baseToDecimal(numberBase, vector);
		
		System.out.println("Input Number: " + number); 
		MasterMindMath.Vectors.showVector(vector);
		System.out.print(" | " + number2);
		*/
		
		data.initialize(boardSize,numOfColors); 
		//boardCheck(data,numOfColors);
		/*
		int numOfRows = (int) Math.pow(2, boardSize); 
		int[][] board = new int[numOfRows][boardSize];
		int[][] outputBoard = data.fillBoardGeneric(0, numOfRows, 0, new int[boardSize], board, 2);
		genericBoardCheck(outputBoard, 2);
		*/
		
		data.update(); 
		
	}
	
	
}
