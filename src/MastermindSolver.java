
public class MastermindSolver {
	private static void boardCheck(LibraryOfPossibilities data, int numOfColors) {
		int sum; 
		for (int i = 0; i < data.getBoard().length; i++) {
			System.out.println();
			sum = 0; 
			for (int j = 0; j < data.getBoard()[0].length; j++) {
				System.out.print(" " + data.getBoard()[i][j]);
				sum = sum + data.getBoard()[i][j]*
						(int) Math.pow(numOfColors,data.getBoard()[0].length-j-1);
			}
			System.out.print(" | " + sum); 
		}
	}
	
	public static void main(String[] args) {
		LibraryOfPossibilities data = new LibraryOfPossibilities();
		
		int boardSize = 5; 
		int numOfColors = 3; 
		data.initialize(boardSize,numOfColors); 
		
		boardCheck(data, numOfColors);
		
		
	}
	
	
}
