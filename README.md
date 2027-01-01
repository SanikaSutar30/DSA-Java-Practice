# DSA Java Practice

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![LeetCode](https://img.shields.io/badge/LeetCode-Practice-FFA116?style=for-the-badge&logo=leetcode)
![GeeksforGeeks](https://img.shields.io/badge/GeeksforGeeks-Practice-2F8D46?style=for-the-badge&logo=geeksforgeeks)
![GitHub](https://img.shields.io/badge/GitHub-DSA-black?style=for-the-badge&logo=github)

## About This Repository

This repository contains a structured collection of Data Structures
and Algorithms (DSA) problems implemented in Java.

It focuses on strengthening problem-solving skills, understanding
algorithmic patterns, improving code efficiency, and preparing for
technical interviews and coding assessments.

The repository includes problems from LeetCode, GeeksforGeeks,
and publicly shareable coding assessment practice questions.

## Objectives

- Strengthen Data Structures and Algorithms fundamentals.
- Improve logical thinking and problem-solving skills.
- Explore brute-force, better, and optimal approaches.
- Understand time and space complexity.
- Practice medium and hard-level coding problems.
- Prepare for technical interviews and coding assessments.
- Maintain consistent coding practice.

## Technologies and Tools

| Technology         | Purpose                   |
| ------------------ | ------------------------- |
| Java 17            | Programming language      |
| Visual Studio Code | Development environment   |
| Git                | Version control           |
| GitHub             | Source code management    |
| LeetCode           | Coding practice           |
| GeeksforGeeks      | DSA learning and practice |

## Repository Structure

```text
DSA-Java-Practice/
│
├── src/
│   ├── _01_arrays/
│   ├── _02_strings/
│   ├── _03_hashing/
│   ├── _04_twopointers/
│   ├── _05_slidingwindow/
│   ├── _06_prefixsum/
│   ├── _07_sorting/
│   ├── _08_binarysearch/
│   ├── _09_recursion/
│   ├── _10_backtracking/
│   ├── _11_linkedlist/
│   ├── _12_stack/
│   ├── _13_queue/
│   ├── _14_heap/
│   ├── _15_bitmanipulation/
│   ├── _16_greedy/
│   ├── _17_dynamicprogramming/
│   ├── _18_trees/
│   ├── _19_graphs/
│   ├── _20_trie/
│   ├── _21_numbertheory/
│   ├── _22_segmenttree/
│   └── _23_infosys/
│
├── notes/
├── pseudocode/
├── .gitignore
├── LICENSE
└── README.md
```

The above structure represents the planned topic-wise organization.
Folders will be added as problems are completed.

## DSA Progress Tracker

| No. | Topic                  | Problems Added | Status  |
| --- | ---------------------- | -------------: | ------- |
| 01  | Arrays                 |              25 | In Progress |
| 02  | Strings                |              1 | In Progress |
| 03  | Hashing                |              1 | In Progress |
| 04  | Two Pointers           |              0 | Pending |
| 05  | Sliding Window         |              0 | Pending |
| 06  | Prefix Sum             |              1 | In Progress |
| 07  | Sorting                |              0 | Pending |
| 08  | Binary Search          |              3 | In Progress |
| 09  | Recursion              |              0 | Pending |
| 10  | Backtracking           |              0 | Pending |
| 11  | Linked List            |              0 | Pending |
| 12  | Stack                  |              2 | In Progress |
| 13  | Queue                  |              0 | Pending |
| 14  | Heap                   |              0 | Pending |
| 15  | Bit Manipulation       |              0 | Pending |
| 16  | Greedy Algorithms      |              0 | Pending |
| 17  | Dynamic Programming    |              12 | In Progress |
| 18  | Trees                  |              0 | Pending |
| 19  | Graphs                 |              2 | In Progress |
| 20  | Trie                   |              0 | Pending |
| 21  | Number Theory          |              2 | In Progress |
| 22  | Segment Tree           |              0 | Pending |
| 23  | Custom Coding Problems |              1 | In Progress |

## Problem Statistics

| Difficulty | Solutions Added |
| ---------- | --------------: |
| Easy       |              20 |
| Medium     |               27 |
| Hard       |               1 |
| Unrated    |               2 |
| **Total**  |          **50** |

## Problem-Solving Methodology

Each problem is approached through the following steps:

1. Understand the problem statement.
2. Analyze constraints and requirements.
3. Identify the appropriate DSA pattern.
4. Explore the brute-force approach.
5. Explore better and optimal approaches.
6. Implement the solution in Java.
7. Perform a dry run.
8. Analyze time and space complexity.
9. Test sample inputs and edge cases.
10. Document and upload the solution.

## Problem Index

### Arrays

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 0136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | Brute Force, HashMap, XOR | [View Solution](src/_01_arrays/_1_SingleNumber.java) |
| 0001 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Brute Force, Sorting + Two Pointers, Two-Pass HashMap, One-Pass HashMap, Sorting + Binary Search | [View Solution](src/_01_arrays/_2_TwoSum.java) |
| 0217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Brute Force, Sorting, HashMap, HashSet (`contains()`), HashSet (`add()`) | [View Solution](src/_01_arrays/_3_ContainsDuplicate.java) |
| 0053 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Brute Force, Running Sum, Prefix Sum Array, Minimum Prefix, Divide and Conquer, Dynamic Programming, Kadane's Algorithm (three variants) | [View Solution](src/_01_arrays/_4_MaximumSubarray.java) |
| GFG | [Left Rotation](https://www.geeksforgeeks.org/problems/rotate-array-by-n-elements-1587115621/1) | Easy (practice) | Brute Force, Temporary Array, Modular Indexing, Reversal Algorithm (two methods) | [View Solution](src/_01_arrays/_5_LeftRotation.java) |
| 0189 | [Rotate Array (Right Rotation)](https://leetcode.com/problems/rotate-array/) | Medium | Reversal Algorithm (parts first, whole first) | [View Solution](src/_01_arrays/_6_RightRotation.java) |
| 0268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Brute Force, Sorting, HashSet, Frequency Array, Mathematical Sum, XOR | [View Solution](src/_01_arrays/_7_MissingNumber.java) |
| 3731 | [Find Missing Elements](https://leetcode.com/problems/find-missing-elements/) | Easy | Brute Force, Sorting, HashSet, Frequency Array | [View Solution](src/_01_arrays/_8_FindMissingElements.java) |
| GFG | Count Pairs with Given Sum | Unrated (practice) | Brute Force, Sorting + Binary Search (Lower/Upper Bound), One-Pass HashMap | [View Solution](src/_01_arrays/_9_CountPairsWithGivenSum.java) |

| Mock Q1 | Largest Element in an Array | Easy (practice) | Linear Traversal, Recursion, Sorting (comparison only), Sorted Array | [View Solution](src/_01_arrays/_10_LargestElement.java) |
| Mock Q2 | Frequency of Each Element | Easy (practice) | Nested Loops, Sorting, Frequency Array, HashMap, TreeMap, LinkedHashMap | [View Solution](src/_01_arrays/_11_FrequencyOfElements.java) |
| 1207 | [Unique Number of Occurrences](https://leetcode.com/problems/unique-number-of-occurrences/) | Easy | Nested Loops, Sorting, HashMap + HashSet (three methods), Frequency Array | [View Solution](src/_01_arrays/_12_UniqueNumberOfOccurrences.java) |
| 2956 | [Find Common Elements Between Two Arrays](https://leetcode.com/problems/find-common-elements-between-two-arrays/) | Easy | Brute Force, Sorting + Binary Search (two methods), HashMap (two methods), HashSet, Frequency Array | [View Solution](src/_01_arrays/_13_FindCommonElementsBetweenTwoArrays.java) |
| 0442 | [Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/) | Medium | Brute Force, Sorting, HashMap (two methods), HashSet (two methods), Frequency Array (two methods), Cyclic Sort, Negative Marking | [View Solution](src/_01_arrays/_14_FindAllDuplicatesInAnArray.java) |

| 0287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Medium | Brute Force, Sorting (two variants), HashMap (two), HashSet (two), Frequency Array (two), Negative Marking, Cyclic Sort, Binary Search on Values, Bit Counting, Floyd's Cycle Detection | [View Solution](src/_01_arrays/_15_FindTheDuplicateNumber.java) |

| 0121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Brute Force, Prefix Minimum, Suffix Maximum, Dynamic Programming (two variants), Kadane (two variants), Greedy (three variants) | [View Solution](src/_01_arrays/_16_BestTimeToBuyAndSellStock.java) |

| Practice | Minimum Lights to Illuminate a Road | Medium | Direct Marking + Greedy, Interval Sorting + Greedy, Difference Array + Prefix Sum + Greedy | [View Solution](src/_01_arrays/_17_MinimumLightsToIlluminateARoad.java) |

| 0128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Brute Force, Sorting, Sorting + Binary Search (two variants), HashMap Boundary Length, HashSet, Union Find | [View Solution](src/_01_arrays/_18_LongestConsecutiveSequence.java) |

| 0238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Brute Force, Division with Zero Handling (practice only), Prefix and Suffix Arrays, Prefix Array + Running Suffix, Space-Optimized Prefix and Suffix (two variants) | [View Solution](src/_01_arrays/_19_ProductOfArrayExceptSelf.java) |

| 0152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | Brute Force, Running Product, Prefix and Suffix Product, Dynamic Programming, Modified Kadane (two variants) | [View Solution](src/_01_arrays/_20_MaximumProductSubarray.java) |

| 0031 | [Next Permutation](https://leetcode.com/problems/next-permutation/) | Medium | Generate All Permutations + Sorting, Pivot + Swap + Sort, Pivot + Swap + Reverse | [View Solution](src/_01_arrays/_21_NextPermutation.java) |

| 0041 | [First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Hard | Brute Force, Sorting, HashSet, Frequency Array, Boolean Array, Negative Marking, Cyclic Sort | [View Solution](src/_01_arrays/_22_FirstMissingPositive.java) |

| 0169 | [Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Brute Force, Sorting, HashMap, One-Pass HashMap, Divide and Conquer, Bit Counting, Boyer-Moore Voting | [View Solution](src/_01_arrays/_23_MajorityElement.java) |

| HackerRank | [Pairs](https://www.hackerrank.com/challenges/pairs/problem) | Medium | Brute Force, Sorting + Binary Search, One-Pass HashMap | [View Solution](src/_01_arrays/_24_Pairs.java) |

| 0229 | [Majority Element II](https://leetcode.com/problems/majority-element-ii/) | Medium | Brute Force, Sorting + Frequency Counting, Two-Pass HashMap, One-Pass HashMap, Extended Boyer-Moore | [View Solution](src/_01_arrays/_25_MajorityElementII.java) |

### Strings

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 0242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Brute Force, Sorting, Two HashMaps, Single HashMap, Frequency Array | [View Solution](src/_02_strings/_1_ValidAnagram.java) |

### Hashing

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 2053 | [Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/) | Easy | Brute Force, Sorting + Binary Search, Two HashSets, LinkedHashMap, Two-Pass HashMap | [View Solution](src/_03_hashing/_1_KthDistinctStringInAnArray.java) |

### Prefix Sum

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 0560 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Brute Force, Running Sum, Prefix Sum Array, All-Sum Frequencies, One-Pass Prefix Sum + HashMap | [View Solution](src/_06_prefixsum/_1_SubarraySumEqualsK.java) |

### Binary Search

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 0033 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Linear Search, Pivot + Binary Search, Modified Binary Search (Recursive and Iterative) | [View Solution](src/_08_binarysearch/_1_SearchInRotatedSortedArray.java) |

| 0153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Linear Search, Sorting, Linear Pivot Search, Binary Pivot Detection, Modified Binary Search, Recursive Binary Search | [View Solution](src/_08_binarysearch/_2_FindMinimumInRotatedSortedArray.java) |

| 0278 | [First Bad Version](https://leetcode.com/problems/first-bad-version/) | Easy | Forward Linear Search, Backward Linear Search, Recursive Binary Search, Iterative Binary Search with Answer, Lower Bound Binary Search | [View Solution](src/_08_binarysearch/_3_FirstBadVersion.java) |

### Stack

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 0020 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | String Replacement, StringBuilder, Stack, Stack + HashMap, ArrayDeque, Custom Character Array Stack | [View Solution](src/_12_stack/_1_ValidParentheses.java) |

| 0503 | [Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/) | Medium | Brute Force (Circular Traversal), Monotonic Stack (Right to Left), Monotonic Stack (Left to Right), ArrayDeque, Custom Integer Array Stack | [View Solution](src/_12_stack/_2_NextGreaterElementII.java) |

### Dynamic Programming

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 0070 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Brute Force Recursion, Memoization, Tabulation, Space-Optimized DP, Mathematical Combinations, Matrix Exponentiation, Fibonacci Fast Doubling | [View Solution](src/_17_dynamicprogramming/_1_ClimbingStairs.java) |

| 0120 | [Triangle](https://leetcode.com/problems/triangle/) | Medium | Brute Force Recursion, Memoization, Top-Down Tabulation, Bottom-Up Tabulation, Space-Optimized DP, In-place DP | [View Solution](src/_17_dynamicprogramming/_2_Triangle.java) |

| 0198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | Brute Force Recursion, Memoization, Tabulation, Space-Optimized DP, Take and Skip DP, In-place DP | [View Solution](src/_17_dynamicprogramming/_3_HouseRobber.java) |

| 0213 | [House Robber II](https://leetcode.com/problems/house-robber-ii/) | Medium | Two Arrays + Tabulation, Range Recursion, Range Memoization, Range Tabulation, Range Space-Optimized DP, Range Take and Skip DP | [View Solution](src/_17_dynamicprogramming/_4_HouseRobberII.java) |

| 0337 | [House Robber III](https://leetcode.com/problems/house-robber-iii/) | Medium | Brute Force Recursion, HashMap Memoization, Two-State Memoization, Postorder DFS + Tree DP, Iterative Postorder + Tree DP | [View Solution](src/_17_dynamicprogramming/_5_HouseRobberIII.java) |

| 0322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Brute Force Recursion, Pick / Not Pick Recursion, 1D Memoization, 2D Memoization, 2D Tabulation, Space-Optimized DP, BFS | [View Solution](src/_17_dynamicprogramming/_6_CoinChange.java) |

| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | Generate Subsequences, Recursion, Memoization, 2D Tabulation, Two-Row DP, Single-Row DP | [View Solution](src/_17_dynamicprogramming/_7_LongestCommonSubsequence.java) |

| 0300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | Generate Subsequences, Pick / Not Pick Recursion, 2D Memoization, 2D Tabulation, Space-Optimized Tabulation, 1D DP (two variants), Binary Search + Patience Sorting | [View Solution](src/_17_dynamicprogramming/_8_LongestIncreasingSubsequence.java) |

| 0673 | [Number of Longest Increasing Subsequences](https://leetcode.com/problems/number-of-longest-increasing-subsequence/) | Medium | Generate Subsequences, Pick / Not Pick Recursion, 2D Memoization, Length and Count DP Arrays, Segment Tree, Fenwick Tree | [View Solution](src/_17_dynamicprogramming/_9_NumberOfLongestIncreasingSubsequences.java) |

| 0072 | [Edit Distance](https://leetcode.com/problems/edit-distance/) | Medium | Brute Force Recursion, Memoization, 2D Tabulation, Two-Row DP, Single-Row DP | [View Solution](src/_17_dynamicprogramming/_10_EditDistance.java) |

| 0139 | [Word Break](https://leetcode.com/problems/word-break/) | Medium | Brute Force Recursion, Memoization + HashSet, Bottom-Up DP, Maximum Word Length DP (forward and backward traversal), BFS, Trie + DP | [View Solution](src/_17_dynamicprogramming/_11_WordBreak.java) |

| 0516 | [Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/) | Medium | Generate Subsequences, Two-Pointer Recursion, Memoization, 2D Interval DP, LCS, Two-Row LCS, Single-Array Interval DP | [View Solution](src/_17_dynamicprogramming/_12_LongestPalindromicSubsequence.java) |

### Graphs

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| Practice | Maximum Vertex-Profit Path in a DAG | Medium (practice) | Brute Force DFS, DFS + Memoization, DFS Topological Sort + DP, Kahn's Algorithm + DP | [View Solution](src/_19_graphs/_1_MaxProfitInDAG.java) |

| 1791 | [Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/) | Easy | Brute Force, Frequency Array, HashMap, HashSet, Adjacency List, First Two Edges | [View Solution](src/_19_graphs/_2_FindCenterOfStarGraph.java) |

### Number Theory

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| Mock Q3 | Check if a Number is Prime | Easy (practice) | Count Factors, Trial Division, Square Root, Skip Even Divisors, 6k ± 1 | [View Solution](src/_21_numbertheory/_1_PrimeNumber.java) |
| HackerRank | [Between Two Sets](https://www.hackerrank.com/challenges/between-two-sets/problem) | Easy (practice) | Brute Force, LCM + GCD, Divisor Counting | [View Solution](src/_21_numbertheory/_2_BetweenTwoSets.java) |

### Custom Coding Problems (Infosys)

| Problem No. | Problem Name | Difficulty | Approach | Java Solution |
| ----------- | ------------ | ---------- | -------- | ------------- |
| 01 | Unique Subarray Sums | Unrated | Brute Force, Running Sum + HashSet, Prefix Sum + HashSet | [View Solution](src/_23_infosys/_1_UniqueSubarraySums.java) |

The supplied Unique Subarray Sums constraints omit the array-value range; the quadratic baseline may not pass the largest cases.

**Independent Infosys practice:** Start with a separate Java practice template containing a short problem statement, an unimplemented solution method, and a runnable `main()` with test cases and expected outputs. Keep completed solutions separate and do not count a practice template as a new unique problem.

- [Question 1 — Unique Subarray Sums practice template](src/_23_infosys/_1_UniqueSubarraySums_Practice.java)

Additional topic-wise sections will be added as practice progresses.

## How to Run the Programs

### Prerequisites

- Java Development Kit (JDK) 17 or above
- Git
- Visual Studio Code (optional)

### Clone the Repository

```bash
git clone https://github.com/SanikaSutar30/DSA-Java-Practice.git
cd DSA-Java-Practice
```

Java programs can be executed using Visual Studio Code
or compiled and executed using the Java command-line tools.

## Practice Platforms

- [GeeksforGeeks Profile](https://www.geeksforgeeks.org/profile/sanikasutar2003)
- [LeetCode Profile](https://leetcode.com/u/SanikaSutar_2003/)

## Author

**Sanika Sutar**

B.Tech Graduate | Java Full Stack Developer

Passionate about Java development, Data Structures and Algorithms,
problem-solving, and continuous learning.

- [GitHub Profile](https://github.com/SanikaSutar30)
- [GeeksforGeeks](https://www.geeksforgeeks.org/profile/sanikasutar2003)

## License

This repository is licensed under the MIT License.
See the [LICENSE](LICENSE) file for details.

---

Consistent Practice | Continuous Learning | Better Problem Solving
