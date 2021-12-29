package MasterMindMath;

public class Vectors {
	
	public static int[] invertBinaryVector(int[] binaryVector) {
		int[] invertedVector = new int[binaryVector.length];  
		for (int i = 0; i < binaryVector.length; i++) {
			if(binaryVector[i]==0) {
				invertedVector[i] = 1; 
			}else {
				invertedVector[i] = 0; 
			}
		}
		return invertedVector; 
	}
	
	public static void showVector(int[] vector) {
		System.out.println(" "); 
		for (int i = 0; i < vector.length; i++) {
			System.out.print(" " + (vector[i]));
		}
	}
	
	public static int[] vectorEntityMultiplication(int[] vectorA, int[] vectorB) {
		int[] outputVector = new int[vectorA.length]; 
		if (vectorA.length==vectorB.length) {
			for (int i = 0; i < vectorA.length; i++) {
				outputVector[i] = vectorA[i]*vectorB[i]; 
			}
		}
		return outputVector; 
	}
	
	public static int[] vectorSubtraction(int[] vectorA, int[] vectorB) {
		int[] outputVector = new int[vectorA.length];
		if (vectorA.length==vectorB.length) {
			for (int i = 0; i < vectorA.length; i++) {
				outputVector[i] = vectorA[i] - vectorB[i]; 
			}
		}
		return outputVector; 
	}
	
	public static int vectorSum(int[] vector) {
		int total = 0; 
		for (int i = 0; i < vector.length; i++) {
			total = total +  vector[i]; 
		}
		return total; 
	}
	
}
