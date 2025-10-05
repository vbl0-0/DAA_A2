# Max-Heap Implementation

## Overview
This project implements the **Max-Heap** data structure in Java as part of **Assignment 2: Algorithmic Analysis and Peer Code Review**.  
The program supports key heap operations and collects performance metrics to analyze time complexity and efficiency.

## Implemented Operations
- **insert(key):** Adds a new element and maintains the heap property
- **extractMax():** Removes and returns the largest element
- **getMax():** Returns the maximum element without removing it
- **increaseKey(i, newKey):** Increases a key value and reorders the heap
- **Performance Tracking:** Counts comparisons, swaps, and array accesses

## Performance
The algorithm shows approximately **O(n log n)** growth in operation count as input size increases.  
All results confirm the expected theoretical behavior of heap operations.

| Input Size | Comparisons | Swaps | Array Accesses |
|-------------|--------------|--------|----------------|
| 100         | 714          | 542    | 100            |
| 1,000       | 11,954       | 8,573  | 1,000          |
| 5,000       | 77,385       | 54,829 | 5,000          |
| 10,000      | 170,024      | 119,639| 10,000         |

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/vbl0-0/DAA_A2.git
