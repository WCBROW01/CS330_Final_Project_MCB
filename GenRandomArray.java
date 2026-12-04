import java.util.Random;

/**
 * Generate an array of unique randomly-distributed integers
 * @author Mina Brown
 * @version 1.0
 * Fall 2026
 */
public class GenRandomArray {
	
	/**
	 * Generates an array of unique randomly-distributed integers.
	 * @param n the size of the array
	 * @param a Random instance to generate random numbers with
	 * @return an array of randomly-distributed unique integers
	 */
	public static int[] generate(int n, Random rand) {
		int[] out = new int[n];
		
		// initialize an in-order array of integers from 1 to 4n (inclusive)
		int[] values = new int[4 * n];
		for (int i = 0; i < 4 * n; ++i) values[i] = i + 1;
		
		// fisher-yates shuffle the first n integers in the array and copy to output
		for (int i = 0; i < n; ++i) {
			int swapIndex = i + rand.nextInt(4 * n - i);
			int temp = values[i];
			values[i] = values[swapIndex];
			values[swapIndex] = temp;
			out[i] = values[i];
		}

		return out;
	}

	/**
	 * Test program
	 */
	public static void main(String[] args) {
		Random rand = new Random();
		long startTime = System.nanoTime();
		int[] arr = generate(25, rand);
		long execTime = System.nanoTime() - startTime;
		System.out.printf("Execution time: %dns\n", execTime);
		for (int i = 0; i < arr.length; ++i) {
			System.out.printf("%d ", arr[i]);
		}
	}
}
