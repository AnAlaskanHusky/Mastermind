
public class LibraryOfPossibilities {
	private int[][] board;
	private boolean[] possibleCandidates; 
	private int numOfColors = 0; 
	
	public int[][] getBoard(){
		return board; 
	}
	
	public void initialize(int boardSize, int inputNumOfColors) {
		numOfColors = inputNumOfColors; 
		
		int numOfRows = (int) Math.pow(numOfColors, boardSize); 
		int numOfCols = boardSize;
		board = new int[numOfRows][numOfCols]; 
		 
		
		int[] rowData = new int[numOfCols];
		fillBoard(0, numOfRows, 0, rowData); 
		
		possibleCandidates = new boolean[numOfRows];
		for (int i = 0; i < numOfRows; i++) {
			possibleCandidates[i] = true; 
		}
		
	}
	
	private void fillBoard(int startingRow, int numOfRows,
			int startingCol, int[] rowData) {

		int numOfRowsInGroup = numOfRows / numOfColors;
		int newStartingRow;
		int newStartingCol = startingCol + 1; 
		
		
		if (startingCol + 1 < board[0].length) {
			for (int i = 0; i < numOfColors; i++) {
				rowData[startingCol] = i; 
				newStartingRow = startingRow + numOfRowsInGroup*i; 
				fillBoard(newStartingRow, numOfRowsInGroup, newStartingCol, rowData);								
			}
		}else {
			
			for (int i = 0; i < numOfColors; i++) {
				board[startingRow + i][startingCol] = i;
			}
			
			for (int i = startingRow; i < startingRow + numOfRows; i++) {			
				for (int j = 0; j < startingCol; j++) {
					board[i][j] = rowData[j]; 
				}				
			}
			
		}
		
 
	}
	
}
