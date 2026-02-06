## Problem Interpretation Cheat Sheet

### Common Terms and Their Meanings

| Term/Phrase | Typical Meaning in Algorithm Problems |
|-------------|--------------------------------------|
| "Non-repeating" | Appears exactly once in the entire collection |
| "Unique" | Occurs only once in the collection |
| "Distinct" | Different from others (no duplicates) |
| "Maximum/minimum" | Highest/lowest value according to some ordering |
| "Consecutive" | Elements that are adjacent in order or position |
| "Substring" | A contiguous sequence of characters within a string |
| "Subarray" | A contiguous part of an array |
| "Subsequence" | A sequence derived from another by deleting elements without changing order |
| "In-place" | Algorithm should modify the input directly without using extra space |
| "Return" | Create a new result, don't modify the input |
| "Optimal" | Solution with best time/space complexity |
| "Valid" | Meets all specified constraints |
| "Circular" | The end connects to the beginning (wraparound) |
| "Balanced" | Equal distribution or matching opening/closing elements |
| "Path" | Sequence of connected nodes or positions |

### Common Problem Patterns

| Pattern | Description | Example Problem Types |
|---------|-------------|----------------------|
| Frequency Counting | Count occurrences of elements | Character frequency, majority element |
| Two Pointers | Use two pointers to traverse data | Palindrome check, remove duplicates |
| Sliding Window | Fixed or variable size window moving through data | Max sum subarray of size K, longest substring |
| Binary Search | Divide and conquer on sorted data | Search in rotated array, find element bounds |
| DFS/BFS | Graph/tree traversal strategies | Path finding, connected components |
| Backtracking | Build solutions incrementally and abandon invalid paths | Permutations, combinations, sudoku solver |
| Dynamic Programming | Break problem into overlapping subproblems | Fibonacci, longest common subsequence |
| Greedy | Make locally optimal choice at each stage | Activity selection, coin change |

### Common Clarification Questions

1. **Input Clarifications**:
   - "What's the expected size/range of the input?"
   - "Can the input be empty or null?"
   - "Are there any constraints on the values in the input?"

2. **Output Clarifications**:
   - "Should I return the actual elements or their indices?"
   - "If multiple solutions exist, which one should I return?"
   - "What should I return if no solution exists?"

3. **Edge Case Clarifications**:
   - "How should I handle duplicate elements?"
   - "What if the input is already sorted/unsorted?"
   - "Are there any special characters or negative numbers to consider?"

4. **Efficiency Clarifications**:
   - "Is there a specific time or space complexity requirement?"
   - "Should I optimize for time or space?"
   - "Is an in-place solution required?"

## Key Resources
- Codingame for practice problems
- Java API documentation for syntax reference
- GeeksforGeeks for algorithm explanations
- Visualgo.net for algorithm visualizations
- LeetCode "Explore" section for problem pattern categorization

## Tips
- Focus on understanding the approach rather than memorizing solutions
- Practice explaining your thinking process out loud
- Start with brute force solutions, then optimize
- Review Java Collections framework regularly
- Always clarify problem statements before coding
