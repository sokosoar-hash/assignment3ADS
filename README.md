![img_1.png](img_1.png)


![img_2.png](img_2.png)



![img_3.png](img_3.png)
 Assignment 3: Sorting and Searching Algorithm Analysis

A. Project Overview

This project implements and compares fundamental sorting and searching algorithms to understand their performance characteristics and practical efficiency. We compare a basic sorting algorithm (Selection Sort) with an advanced one (Merge Sort) and utilize Binary Search for efficient data retrieval.

B. Algorithm Descriptions

Selection Sort (Basic)
Selection Sort works by repeatedly finding the minimum element from the unsorted portion of the array and swapping it with the first unsorted element.

Time Complexity: $O(n^2)$

Merge Sort (Advanced)

Merge Sort is a "divide and conquer" algorithm. It recursively splits the array into two halves, sorts each half, and then merges them back together. 

Time Complexity: $O(n \log n)$

Binary Search (Searching)

Binary Search finds the position of a target value within a sorted array by repeatedly dividing the search interval in half.

Time Complexity: $O(\log n)$

C. Experimental Results

| Array Size | Selection Sort (ns) | Merge Sort (ns) |
|------------|---------------------|-----------------|
| 10         | 62,400              | 82,200          |
| 100        | 92,600              | 57,900          |
| 1000       | 39,759,100          | 5,383,600       |



D. Analysis

Faster Algorithm: Merge Sort is significantly faster on large datasets (1000+ elements) because its $O(n \log n)$ complexity scales much better than the $O(n^2)$ complexity of Selection Sort.

Input Size: As the array size increases, the execution time for Selection Sort grows quadratically, while Merge Sort grows logarithmically.

Sorted vs Unsorted: Pre-sorted data does not significantly improve Selection Sort, but it is a requirement for Binary Search to function correctly.

Binary Search Requirement: Binary Search requires a sorted array to correctly discard half of the search space based on whether the target is greater or smaller than the middle element.

E. Reflection

Implementing these algorithms provided a clear understanding of the difference between theoretical Big-O complexity and practical execution time. While simple algorithms are easy to implement, they become inefficient for large datasets. The main challenge was ensuring accurate time measurements using `System.nanoTime()` and managing the recursive structure of Merge Sort.