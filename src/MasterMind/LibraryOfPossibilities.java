package MasterMind;

import MasterMindMath.*; 
import java.util.Scanner;

public class LibraryOfPossibilities {
	private int[][] board;
	private int boardLength; 
	private boolean[] possibleCandidates; 
	private int numOfColors = 0; 
	private int[] currentGuess; 
	private int guessRow; 
	private int numberOfGuesses = 0; 
	private int boardPossibilities = 0; 
	
	private int countPossibilities() {
		int count = 0;
		for (int i = 0; i < possibleCandidates.length; i++) {
			if(possibleCandidates[i] == true){
				count = count + 1; 
			}
		}
		
		    
		boardPossibilities = count; 
		return count; 
	}
	private void displayNumberOfPossibilities() {
		System.out.println(" ");
		System.out.println("Number of Possibilities: " + boardPossibilities);
	}
	private void eliminateWithCorrectPlace(int correctPlace) {
		placeMatchSome(correctPlace);
	}
	
	
	private void eliminateWithCorrectValue(int numMatches) {
		valueEliminateWithSequentialCheck(numMatches);
	}
	
	private void fillBoard(int startingRow, int numOfRows,
			int startingCol, int[] rowData) {

		int numOfRowsInGroup = numOfRows / numOfColors;
		int newStartingRow;
		int newStartingCol = startingCol + 1; 
		
		
		if (startingCol + 1 < board[0].length) {
			for (int i = 0; i < numOfColors; i++) {
				rowData[startingCol] = i + 1; 
				newStartingRow = startingRow + numOfRowsInGroup*i; 
				fillBoard(newStartingRow, numOfRowsInGroup, newStartingCol, rowData);								
			}
		}else {
			
			for (int i = 0; i < numOfColors; i++) {
				board[startingRow + i][startingCol] = i + 1;
			}
			
			for (int i = startingRow; i < startingRow + numOfRows; i++) {			
				for (int j = 0; j < startingCol; j++) {
					board[i][j] = rowData[j]; 
				}				
			}			
		}
	}
	
	public static int[][] fillBoardGeneric(int startingRow, int numOfRows,
			int startingCol, int[] rowData, int[][] inputBoard, int numberOfColors) {

		int numOfRowsInGroup = numOfRows / numberOfColors;
		int newStartingRow;
		int newStartingCol = startingCol + 1; 
		
		
		if (startingCol + 1 < inputBoard[0].length) {
			for (int i = 0; i < numberOfColors; i++) {
				rowData[startingCol] = i; 
				newStartingRow = startingRow + numOfRowsInGroup*i; 
				fillBoardGeneric(newStartingRow, numOfRowsInGroup, 
						newStartingCol, rowData, inputBoard, numberOfColors);								
			}
		}else {
			
			for (int i = 0; i < numberOfColors; i++) {
				inputBoard[startingRow + i][startingCol] = i;
			}
			
			for (int i = startingRow; i < startingRow + numOfRows; i++) {			
				for (int j = 0; j < startingCol; j++) {
					inputBoard[i][j] = rowData[j]; 
				}				
			}			
		}
		return inputBoard; 
	}
	
	private void fillBoardWithBaseChange() {
		//int numberBase = numOfColors; 		 
		int[] vector; 
		for (int i = 0; i < boardPossibilities; i++) {
			
			
			vector = MasterMindMath.BaseChange.
					changeBaseInput(numOfColors, boardLength, i, board[i]); 
			//MasterMindMath.Vectors.showVector(board[i]);
			for(int j = 0; j < vector.length; j++) {				
				board[i][j] = vector[j] + 1; 
			}
			 
			
			/*
			vector = MasterMindMath.BaseChange.
					changeBaseInput(numOfColors, places, i, board[i]);
			MasterMindMath.Vectors.showVector(vector);
			for(int j = 0; j < places; j++) {
				board[i][j] = vector[j] + 1; 
			}
			*/
			
		}
		
		
	}
	
	public int[][] getBoard(){
		return board; 
	}
	
	public void initialize(int boardSize, int inputNumOfColors) {
		numOfColors = inputNumOfColors; 
		
		int numOfRows = (int) Math.pow(numOfColors, boardSize);
		boardPossibilities = numOfRows; 
		int numOfCols = boardSize;
		boardLength = boardSize; 
		long startTime = System.currentTimeMillis();
		board = new int[numOfRows][numOfCols]; 
		long endTime = System.currentTimeMillis();
		System.out.println(" "); 
		System.out.println("Duration to create Matrix: " + (endTime - startTime)); 
		
		int[] rowData = new int[numOfCols];
		startTime = System.currentTimeMillis();
		fillBoard(0, numOfRows, 0, rowData);
		//fillBoardWithBaseChange();
		endTime = System.currentTimeMillis();
		System.out.println("Duration to Fill Board: " + (endTime - startTime)); 
		
		
		possibleCandidates = new boolean[numOfRows];
		for (int i = 0; i < numOfRows; i++) {
			possibleCandidates[i] = true;
		}
		
		
		numberOfGuesses = numberOfGuesses + 1; 
		int firstGuess = (int) (Math.random()*numOfRows);
		//firstGuess = 3; 
		guessRow = firstGuess; 
		
		System.out.println(" ");
		System.out.println("Number of Possibilities:" + numOfRows);
		
		System.out.println("Guess " + numberOfGuesses + ", Row: " + firstGuess); 
				
		currentGuess = new int[board[0].length]; 
		for (int i = 0; i < board[firstGuess].length; i++) {
			System.out.print(" " + board[firstGuess][i]);
			currentGuess[i] = board[firstGuess][i]; 
		}
		
	}
	
	
	
	private void nextGuess() {
		possibleCandidates[guessRow] = false; 
		for (int i = 0; i < possibleCandidates.length; i++) {
			if(possibleCandidates[i]==true) {
				currentGuess = board[i];
				guessRow = i; 
				break;
			}
		}
		numberOfGuesses = numberOfGuesses + 1;
		
		System.out.println("Guess " + numberOfGuesses + ", Row: " + guessRow); 
		for (int i = 0; i < currentGuess.length; i++) {
			System.out.print(" " + currentGuess[i]);
		}
		 
	}
	
	private void placeMatchAll() {
		for (int i = 0; i < board.length; i++) {
			if (i!=guessRow) {
				possibleCandidates[i] = false; 
			}
		}
	}
	
	private void placeMatchSome(int numMatches) {
		int placeMatches; 
		for (int i = 0; i < board.length; i++) {
			if (possibleCandidates[i]==true) {
				placeMatches = 0; 
				for (int j = 0; j < currentGuess.length; j++) {
					if(board[i][j] == currentGuess[j]) {
						placeMatches = placeMatches + 1; 
					}
				}
				
				if (placeMatches!=numMatches) {
					possibleCandidates[i] = false; 
				}
			}
		}
	}
	
	private void placeMatchZero() {
		for (int i = 0; i < board.length; i++) {
			if (possibleCandidates[i]==true) {
				for (int j = 0; j < currentGuess.length; j++) {
					if(board[i][j] == currentGuess[j]) {
						possibleCandidates[i] = false; 
						break; 
					}
				}
			}
		}
	}
	
	public void update() {
		int counter = 0; 
		int numberOfPossibilities = countPossibilities(); 
		while(numberOfPossibilities>1) {
			
			Scanner myObj = new Scanner(System.in);  // Create a Scanner object
			System.out.println(" ");
		    System.out.println("Enter Number of Correct Values in Correct Places: ");
		    int correctPlace = myObj.nextInt();
		    System.out.println("Correct Places: " + correctPlace); 
		    eliminateWithCorrectPlace(correctPlace); 

		    numberOfPossibilities = countPossibilities();
		    displayNumberOfPossibilities();
		    
			System.out.println("Enter Number of Correct Values in Incorrect Places: ");
		    int correctValue = myObj.nextInt();
		    System.out.println("Correct Values: " + correctValue); 
		    eliminateWithCorrectValue(correctValue + correctPlace); 
		    
		    numberOfPossibilities = countPossibilities();
		    
		    if (numberOfPossibilities < 250) {
		    	visualizePossibilities();
		    }
		    displayNumberOfPossibilities();
	    	nextGuess();
		    
		    
		    counter = counter + 1; 
		    if (counter>50) {
		    	System.out.println("Unable to Solve Debug Code");
		    	break; 
		    }
		}
		System.out.println(" "); 
		System.out.print("Solution: ");
		Vectors.showVector(currentGuess);
	    
	}
	
	private void valueEliminateWithColorCount(int numMatches) {
		int valueMatches; 
		int[] boardVector; 
		int[] boardVectorColors = new int[board[0].length];
		int[] guessVectorColors = new int[board[0].length];
		int[] colorAlignmentCount = new int[numOfColors];
		int[] vectorMaxColorCount = new int[numOfColors];
		int colorNumber = 0; 
		
		for (int i = 0; i < board.length; i++) {
			if (possibleCandidates[i]==true) {
				boardVector = board[i]; 
				
				for(int j = 0; j < vectorMaxColorCount.length; j++) {
					vectorMaxColorCount[j] = numOfColors; 
					colorAlignmentCount[j] = 0; 
				}
							
				valueMatches = 0; 
				for (int j = 0; j < numOfColors; j++) {
					colorNumber = j + 1; 
					
					for(int k = 0; k < currentGuess.length; k++) {					
							
					}
					
				}
				
				if(valueMatches!=numMatches) {
					possibleCandidates[i] = false; 
				}
			}	
		}
	}
	
	private void valueEliminateWithSequentialCheck(int numMatches) {
		int valueMatches; 
		int[] boardVector; 
		
		boolean[] entryUsed = new boolean[board[0].length];
		
		for (int i = 0; i < board.length; i++) {
			if (possibleCandidates[i]==true) {
				boardVector = board[i]; 
				
				for(int j = 0; j < entryUsed.length; j++) {
					entryUsed[j] = false; 
				}
				
				valueMatches = 0; 
				for(int j = 0; j < currentGuess.length; j++) {
					for (int k = 0; k < boardVector.length; k++) {
						//if (j != k) {
							if (entryUsed[k]==false) {
								if(currentGuess[j]==boardVector[k]) {								
									valueMatches = valueMatches + 1;
									entryUsed[k] = true;
									break; 
								}
							}
						//}
					}
				}
				
				if(valueMatches!=numMatches) {
					possibleCandidates[i] = false; 
				}
			}	
		}
	}
	
	private void visualizePossibilities() {
		int sum; 
		System.out.println("Possibilities: ");
		for (int i = 0; i < board.length; i++) {
			if(possibleCandidates[i]==true) {
				System.out.println(" ");
				sum = 0; 
				for (int j = 0; j < board[0].length; j++) {
					System.out.print(" " + (board[i][j]));
					sum = sum + (board[i][j] - 1)*
							(int) Math.pow(numOfColors,board[0].length-j-1);
				}
				System.out.print(" | " + sum);
			}
		}
		System.out.println(" ");

	}
	
}
