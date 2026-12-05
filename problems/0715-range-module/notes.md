## The task

Track a set of real numbers as a union of **half-open ranges** `[left, right)`:
`addRange` adds a range, `removeRange` removes one, and `queryRange` tells whether **every** number of a range
is currently tracked.

## Background

**The invariant: a sorted list of disjoint ranges that do not touch.** Every operation restores it.

- **add `[l, r)`**: every existing range that overlaps **or touches** the new one (`end ≥ l` and
  `start ≤ r`) is absorbed: the new range grows to the smallest start and the largest end. The others stay.
  This is problem 57 (insert interval).
- **remove `[l, r)`**: every existing range that overlaps it is cut; up to two pieces survive: the part left of
  `l` and the part right of `r`. Touching is not overlapping here (`end ≤ l` or `start ≥ r` means untouched).
- **query `[l, r)`**: because tracked ranges never touch, the query is covered iff a **single** range contains
  it entirely.

Half-open ranges make all of this free of ±1 adjustments: `[1, 3)` and `[3, 5)` join seamlessly, and removing
`[2, 4)` from `[1, 5)` leaves `[1, 2)` and `[4, 5)`.

**Implementation 1** rebuilds the list in one pass per update: O(n) each; simple and hard to get wrong.

**Implementation 2: a flat list of boundaries.** Store just the sorted endpoints `s₁, e₁, s₂, e₂, …`. A
position's **parity** says where it is: before an even index one is *outside* all ranges, before an odd index
*inside* one. For `add(l, r)`:

```text
i = first index with bounds[i] ≥ l         j = first index with bounds[j] > r
replace bounds[i:j] by   [l] if i is even   +   [r] if j is even
```

Everything between is swallowed; `l` becomes a new start only if it fell outside a range, `r` a new end only
if it fell outside. Removal is the mirror image (keep `l` / `r` when the parity is **odd**), and a query checks
that no boundary lies strictly inside the query and the position is odd. Two binary searches and one splice.

**Faster structures.** A balanced ordered map keyed by range start (`TreeMap`) makes each operation
O(log n + number of ranges removed), which is amortised O(log n); a dynamic segment tree with lazy assignment
handles the same operations over the coordinate range.

## Approaches

### 1. Sorted list of disjoint intervals, rebuilt on every add and remove

**Complexity.** O(n) per operation for `n` stored ranges.

**Choose it when** asked this question; n is at most 10⁴ operations.

<!-- code: interval_list -->

### 2. One sorted list of boundaries (even index: a range starts, odd: it ends) edited with two binary searches

**Complexity.** O(log n) to locate; the splice moves O(n) elements in an array.

**Choose it when** you want the compact formulation; queries are O(log n).

<!-- code: sorted_boundaries -->

## The general form

*Maintain a union of intervals under insertions, deletions and coverage queries:*

- 715 Range Module.
- 57 Insert Interval, 56 Merge Intervals (the add step).
- 352 Data Stream as Disjoint Intervals (add single points).
- 729 / 731 / 732 My Calendar I-III (reject or count overlaps).
- 2276 Count Integers in Intervals (add + total length).

## Edge cases

- Ranges that touch (`[1, 3)` + `[3, 5)` behave as `[1, 5)`).
- A new range that bridges several existing ones.
- Removing from the middle of a range (it splits in two).
- Removing or querying where nothing is tracked.

## Related problems

- 57 Insert Interval, 352 Data Stream as Disjoint Intervals, 729 My Calendar I, 699 Falling Squares.
