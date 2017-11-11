# Backtracking in Java

Backtracking makes a choice, explores the resulting branch, then undoes the choice before trying the next one. Each example saves an independent copy of every result so later choices cannot change it.

- **Subsets** save the current path at every call, including the empty path. Advancing the start index keeps each subset in input order.
- **Permutations** swap a candidate into the next position. Swapping back after recursion restores the array for the next candidate. The method works on a clone to preserve the caller’s array.
- **Combinations** save paths of exactly k elements. If two slots remain, the last element alone cannot fill them, so the loop skips that choice. Choosing zero elements produces one empty combination. Choosing more than the input length produces no combinations.

The methods distinguish input positions. Use distinct input values when you want distinct results by value.

## Big O complexity

For n input elements and 0 ≤ k ≤ n, the time includes copying the results. C(n, k) is the number of ways to choose k positions.

| Example | Time | Auxiliary space | Output space |
| --- | --- | --- | --- |
| All subsets | O((n + 1) · 2ⁿ) | O(n + 1) | O((n + 1) · 2ⁿ) |
| All permutations | O((n + 1) · n!) | O(n + 1) | O((n + 1) · n!) |
| Size-k combinations | O((k + 1) · C(n, k)) | O(k + 1) | O((k + 1) · C(n, k)) |

## Run

```sh
javac Backtracking.java
java Backtracking
```

Expected output

```text
[[], [1], [1, 2], [2]]
[[1, 2], [2, 1]]
[[1, 2], [1, 3], [2, 3]]
```
