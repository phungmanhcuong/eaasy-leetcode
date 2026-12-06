## The task

The `m × n` multiplication table holds `i · j` at row `i`, column `j` (1-indexed). Return its k-th smallest
entry. `m` and `n` go up to 3 · 10⁴, so the table has up to 9 · 10⁸ entries.

## Background

The table cannot be built, let alone sorted. **Binary search on the answer's value** turns the selection
problem into a counting problem.

**The monotone question.** *How many entries are ≤ x?* Call it `count(x)`. It never decreases as `x` grows, and
the k-th smallest entry is **the smallest `x` with `count(x) ≥ k`**.

**Counting is easy here.** Row `i` contains `i, 2i, …, n·i`; the entries not exceeding `x` are the first
`⌊x / i⌋` of them, capped at `n`:

```text
count(x) = Σ over rows i of  min(⌊x / i⌋, n)                      O(m)
```

Binary search over `[1, m·n]` needs about 30 steps: O(m · log(m·n)) in total.

**Why the result is an entry of the table.** The search returns the smallest `x` with `count(x) ≥ k`. If `x`
were not in the table, `count(x − 1)` would equal `count(x)`, so `x − 1` would also satisfy the condition:
contradicting minimality. This argument is needed in every "binary search on the value" solution (378, 719,
786) and is worth stating.

**The heap alternative.** The rows are sorted lists; a k-way merge pops the k smallest entries one at a time:
O(k log m), up to 9 · 10⁸ pops: fine for small `k`, hopeless at the limits. It is the reference for the tests.

**Small refinement.** Iterating over the shorter dimension (swap `m` and `n` if `m > n`) minimises the cost of
`count`.

## Approaches

### 1. Binary search on the value; count the entries <= mid row by row

**Complexity.** O(m · log(m·n)) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_count -->

### 2. Merge the m sorted rows with a heap, popping k times

**Complexity.** O(m + k log m), counting the first heap of m rows: too slow at the limits (marked slow).

**Choose it when** `k` is small.

<!-- code: heap_merge_rows -->

## The general form

See the table in [problem 440](../0440-k-th-smallest-in-lexicographical-order/README.md).

*k-th smallest of an implicit collection: binary search on the value + a fast count of values ≤ x.*

| Problem | Collection | Count of values ≤ x |
|---|---|---|
| 668 Kth Smallest Number in Multiplication Table | i · j | Σ min(x / i, n) |
| 378 Kth Smallest Element in a Sorted Matrix | sorted rows and columns | staircase walk, O(n) |
| 719 Find K-th Smallest Pair Distance | all pair differences | sliding window on the sorted array |
| 786 K-th Smallest Prime Fraction | fractions a[i] / a[j] | two pointers |
| 1201 Ugly Number III | multiples of a, b or c | inclusion-exclusion |

## Edge cases

- `k = 1` and `k = m·n`.
- Values that occur several times in the table.
- A single row or column.
- The largest table (the count needs 64 bits in Java; the bounds fit in 32).

## Related problems

- 378 Kth Smallest Element in a Sorted Matrix, 719 Find K-th Smallest Pair Distance, 786, 440.
