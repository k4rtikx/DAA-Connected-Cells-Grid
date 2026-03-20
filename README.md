# DAA-Connected-Cells-Grid
# Topic = Connected Cells in a Grid
Design and Analysis of Algorithms (DAA) Programming Assignment.

## Student Information
Name: Kartik Singh
Registration Number: 2411021060971

## Problem
Find the size of the **largest connected region of 1s** in a matrix.
Cells are considered connected if they are adjacent **horizontally, vertically, or diagonally**.

## Approach
The problem is solved using **Depth First Search (DFS)**.
Steps:
1. Traverse every cell of the matrix.
2. If a cell contains **1** and is not visited, start DFS.
3. Explore all **8 possible directions** to find connected cells.
4. Count the size of each region.
5. Keep track of the **largest region size**.

## Time Complexity
O(N × M)

## HackerRank Problem
https://www.hackerrank.com/challenges/connected-cell-in-a-grid/problem

## Files in Repository
```
Solution.java
README.md
DAA_Assignment_Report.pdf
```
