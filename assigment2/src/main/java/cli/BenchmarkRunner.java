package cli;

import algorithms.MaxHeap;
import metrics.PerformanceTracker;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) throws Exception {
        int[] sizes = {100, 1000, 10000, 100000};
        int trials = 5;
        String outCsv = "heap_bench.csv";
        if (args.length > 0) outCsv = args[0];

        try (PrintWriter pw = new PrintWriter(new FileWriter(outCsv))) {
            pw.println("n,trial,ms,comparisons,swaps,reads,writes,alloc");
            Random rnd = new Random(42);
            for (int n : sizes) {
                for (int t = 0; t < trials; t++) {
                    int[] arr = new int[n];
                    for (int i = 0; i < n; i++) arr[i] = rnd.nextInt();
                    PerformanceTracker metrics = new PerformanceTracker();

                    long start = System.nanoTime();
                    MaxHeap heap = new MaxHeap(arr, metrics); // build heap bottom-up
                    long buildTime = System.nanoTime();

                    // do some operations: extract half, insert same number
                    int ops = Math.max(1, n / 2);
                    for (int i = 0; i < ops; i++) heap.extractMax();
                    for (int i = 0; i < ops; i++) heap.insert(rnd.nextInt());

                    long end = System.nanoTime();
                    long ms = (end - start) / 1_000_000;
                    pw.printf("%d,%d,%d,%d,%d,%d,%d,%d%n",
                            n, t+1, ms,
                            metrics.getComparisons(),
                            metrics.getSwaps(),
                            metrics.getArrayReads(),
                            metrics.getArrayWrites(),
                            metrics.getAllocations());
                }
                pw.flush();
            }
        }
        System.out.println("Done. CSV -> " + outCsv);
    }
}
