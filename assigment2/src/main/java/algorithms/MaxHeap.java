package algorithms;

import metrics.PerformanceTracker;
import java.util.Arrays;

public class MaxHeap {
    private int[] heap;
    private int size;
    private PerformanceTracker metrics;

    public MaxHeap(int capacity, PerformanceTracker metrics) {
        this.heap = new int[Math.max(2, capacity)];
        this.size = 0;
        this.metrics = metrics == null ? new PerformanceTracker() : metrics;
    }

    public MaxHeap(int[] data, PerformanceTracker metrics) {
        this.metrics = metrics == null ? new PerformanceTracker() : metrics;
        this.heap = Arrays.copyOf(data, Math.max(data.length, 2));
        this.size = data.length;
        buildHeap();
    }

    private void ensureCapacity(int minCap) {
        if (minCap <= heap.length) return;
        int newCap = heap.length * 2;
        while (newCap < minCap) newCap *= 2;
        metrics.recordAllocation(newCap - heap.length);
        heap = Arrays.copyOf(heap, newCap);
    }

    public void insert(int value) {
        ensureCapacity(size + 1);
        heap[size] = value;
        metrics.recordArrayWrite();
        size++;
        siftUp(size - 1);
    }

    public int extractMax() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        int max = heap[0];
        metrics.recordArrayRead(); // read root
        heap[0] = heap[size - 1];
        metrics.recordArrayRead();
        metrics.recordArrayWrite();
        size--;
        siftDown(0);
        return max;
    }

    public void increaseKey(int index, int newValue) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        metrics.recordArrayRead();
        if (newValue < heap[index]) throw new IllegalArgumentException("newValue smaller than current");
        heap[index] = newValue;
        metrics.recordArrayWrite();
        siftUp(index);
    }

    public void merge(MaxHeap other) {
        if (other == null || other.size == 0) return;
        ensureCapacity(size + other.size);
        System.arraycopy(other.heap, 0, heap, size, other.size);
        metrics.recordArrayWrite(other.size);
        size += other.size;
        buildHeap(); // bottom-up O(n)
    }

    private void buildHeap() {
        for (int i = parent(size - 1); i >= 0; i--) {
            siftDown(i);
        }
    }

    private void siftUp(int idx) {
        while (idx > 0) {
            int p = parent(idx);
            metrics.recordArrayRead();
            metrics.recordArrayRead();
            metrics.incrementComparisons();
            if (heap[p] < heap[idx]) {
                swap(p, idx);
                idx = p;
            } else break;
        }
    }

    private void siftDown(int idx) {
        while (true) {
            int l = left(idx), r = right(idx);
            int largest = idx;
            if (l < size) {
                metrics.recordArrayRead();
                metrics.incrementComparisons();
                if (heap[l] > heap[largest]) largest = l;
            }
            if (r < size) {
                metrics.recordArrayRead();
                metrics.incrementComparisons();
                if (heap[r] > heap[largest]) largest = r;
            }
            if (largest != idx) {
                swap(idx, largest);
                idx = largest;
            } else break;
        }
    }

    private void swap(int i, int j) {
        int tmp = heap[i]; metrics.recordArrayRead();
        heap[i] = heap[j]; metrics.recordArrayRead(); metrics.recordArrayWrite();
        heap[j] = tmp; metrics.recordArrayWrite();
        metrics.incrementSwaps();
    }

    private int parent(int i) { return (i - 1) >> 1; }
    private int left(int i) { return (i << 1) + 1; }
    private int right(int i) { return (i << 1) + 2; }

    public int peek() {
        if (size == 0) throw new IllegalStateException("Heap is empty");
        metrics.recordArrayRead();
        return heap[0];
    }

    public int size() { return size; }

    public int[] toArray() {
        return Arrays.copyOf(heap, size);
    }

    public PerformanceTracker metrics() { return metrics; }

    public void clearMetrics() { metrics.reset(); }

    // For CLI checks
    public boolean isValidMaxHeap() {
        for (int i = 1; i < size; i++) {
            int p = parent(i);
            if (heap[p] < heap[i]) return false;
        }
        return true;
    }
}
