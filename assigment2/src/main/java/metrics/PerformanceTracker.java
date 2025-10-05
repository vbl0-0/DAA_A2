package metrics;

public class PerformanceTracker {
    private long comparisons;
    private long swaps;
    private long arrayReads;
    private long arrayWrites;
    private long allocations;

    public void incrementComparisons() { comparisons++; }
    public void incrementSwaps() { swaps++; }
    public void recordArrayRead() { arrayReads++; }
    public void recordArrayRead(int n) { arrayReads += n; }
    public void recordArrayWrite() { arrayWrites++; }
    public void recordArrayWrite(int n) { arrayWrites += n; }
    public void recordAllocation(long bytes) { allocations += bytes; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public long getArrayReads() { return arrayReads; }
    public long getArrayWrites() { return arrayWrites; }
    public long getAllocations() { return allocations; }

    public void reset() {
        comparisons = swaps = arrayReads = arrayWrites = allocations = 0;
    }

    @Override
    public String toString() {
        return String.format("comparisons=%d, swaps=%d, reads=%d, writes=%d, alloc=%d",
                comparisons, swaps, arrayReads, arrayWrites, allocations);
    }
}
