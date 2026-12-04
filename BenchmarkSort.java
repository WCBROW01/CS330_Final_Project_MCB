import java.util.Random;

/**
 * Benchmarking tool for sorting algorithms
 * @author Mina Brown
 * @version 1.0
 * Fall 2026
 */
public class BenchmarkSort {
	
	public static final int BENCHMARK_SIZES[] = { 4, 16, 64, 256, 1024, 4096, 16384, 65536 };
	public static final int EXECUTION_COUNT = 10;
	
	/**
	 * Benchmark a sorting algorithm. Test the sorting algorithm 10 times for each size of list in BENCHMARK_SIZES, and print out a report.
	 * @params sort the sorting algorithm to test
	 */
	public static void benchmark(SortInterface sort, Random rand) {
		for (int listSize : BENCHMARK_SIZES) {
			System.out.printf("List size: %d\n", listSize);
			long ops = 0;
			long runtime = 0;
			for (int i = 0 ; i < EXECUTION_COUNT; ++i) {
				int[] list = GenRandomArray.generate(listSize, rand);
				sort.sort(list);
				ops += sort.getNumOps();
				runtime += sort.getRuntime();
				System.out.printf("Execution #%d:\nOperations: %d\nRuntime: %d.%09ds\n", i, sort.getNumOps(), sort.getRuntime() / 1000000000, sort.getRuntime() % 1000000000);
			}
			long averageOps = ops / 10;
			long averageRuntime = runtime / 10;
			System.out.printf("Average operations: %d\nAverage runtime: %d.%09ds\n\n", averageOps, averageRuntime / 1000000000, averageRuntime % 1000000000);
		}
	}
	
	/**
	 * Entrypoint for the benchmarking tool. Tests bubble sort and quick sort.
	 */
	public static void main(String[] args) {
		/* Keep a seeded random number generator since on some platforms it is seeded from the system time.
		 * Creating a new one every time may initialize some with the same seed, which we don't want. */
		Random rand = new Random();
		System.out.println("Bubble Sort");
		benchmark(new BubbleSort(), rand);
		System.out.println("Quick Sort");
		benchmark(new QuickSort(), rand);
	}
}
