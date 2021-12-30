package MasterMindMath;

public class BaseChange {
	public static int[] changeBase(int numberBase, int places, int number) {
		int[] numberInNewBase = new int[places];
		int  placeValue;
		int baseValue; 
		for (int i = 0; i < places; i++) {
			placeValue = 0;
			baseValue = (int) Math.pow(numberBase,(places - i - 1));
			for (int j = 0; j < numberBase; j++) {
				
				if (number >= baseValue) {
					placeValue = placeValue + 1;
					number = number - baseValue; 
				}else {
					break; 
				}
			}
			numberInNewBase[i] = placeValue; 
		}		
		return numberInNewBase; 
	}
	
	public static int[] changeBaseInput(int numberBase, int places, int number, int[] numberInNewBase) {
		int placeValue;
		int baseValue; 
		for (int i = 0; i < places; i++) {
			placeValue = 0;
			//baseValue = (int) Math.pow(numberBase,(places - i - 1));
			baseValue = exponential(numberBase, places - i - 1);
			/* baseValue = 1; 
			for (int j = 0; j < places - i - 1; j++) {
				baseValue = baseValue*numberBase; 
			}
			*/
			for (int j = 0; j < numberBase; j++) {
				
				if (number >= baseValue) {
					placeValue = placeValue + 1;
					number = number - baseValue; 
				}else {
					break; 
				}
			}
			numberInNewBase[i] = placeValue; 
		}		
		return numberInNewBase; 
	}
	
	public static int baseToDecimal(int numberBase, int[] vector) {
		int highestPower = vector.length - 1;
		int number = 0; 
		for (int i = 0; i < vector.length; i++) {
			number = number + vector[i]*exponential(numberBase, highestPower - i);
		}
		return number; 
	}
	
	public static int exponential(int numberBase, int power) {
		// untested
		int baseValue = 1; 
		for (int j = 0; j < power; j++) {
			baseValue = baseValue*numberBase; 
		}
		return baseValue; 
	}
	
}
