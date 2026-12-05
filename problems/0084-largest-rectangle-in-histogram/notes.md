## The task

A histogram has bars of width 1 and given heights. Return the area of the largest axis-parallel rectangle that
fits inside it.

## Background

**Change the question.** Instead of "which left and right borders?" (O(n²) pairs), ask: **"for each bar, what is
the widest rectangle in which this bar is the lowest?"** Every maximal rectangle has a lowest bar, so the best of
these `n` candidates is the answer.

The rectangle with bar `i` as its lowest extends left and right until a **strictly lower** bar stops it:

```text
area(i) = heights[i] × (right[i] − left[i] − 1)
          left[i]  = nearest lower bar on the left  (or −1)
          right[i] = nearest lower bar on the right (or n)
```

So the problem reduces to **nearest smaller element on each side**, the textbook use of a **monotonic stack**.

**The monotonic stack.** Keep a stack of indices whose heights increase from bottom to top. When a new bar is
lower than the top, the top bar has found its right limit (the new bar); and its left limit is the element below
it on the stack. Pop it, compute its area, repeat. Each index is pushed once and popped once: O(n) in total.

Why the bar below is the left limit: everything that stood between them on the stack was higher and has been
popped, so nothing lower lies in between.

**Sentinel.** Bars still on the stack at the end have no lower bar to their right. Processing one extra bar of
height 0 pops them all with the same code.

## Approaches

### 1. One pass with a stack of rising bars

Pop while the top is **strictly higher** than the new bar. Bars equal to the new one stay; a popped bar's left
limit is then "nearest lower **or equal**", which under-counts the width for the earlier of two equal bars but
the later equal bar gets the full width, so the maximum is still found.

**Complexity.** Time O(n), space O(n).

**Choose it when** asked this question.

<!-- code: monotonic_stack -->

### 2. Nearest smaller bar on each side, then the areas

Two stack passes compute `left[]` and `right[]` explicitly (popping on `>=` to get strictly lower limits), a
third pass takes the maximum.

**Complexity.** Time O(n), space O(n); three passes.

**Choose it when** you want the reduction visible, or the limit arrays are needed for something else (907 Sum of
Subarray Minimums uses exactly these two arrays).

<!-- code: nearest_smaller -->

### 3. Divide at the lowest bar

The largest rectangle either spans the whole range at the height of the lowest bar, or lies entirely to its left
or entirely to its right.

**Complexity.** Finding the minimum by scanning gives O(n log n) on random data and O(n²) on sorted data (n = 10⁵
then times out: marked slow). With a sparse table or segment tree for range minimum it is O(n log n) always.

**Choose it when** explaining the structure; it is the Cartesian-tree view of the same problem.

<!-- code: divide_conquer -->

## The general form

*For every element, find how far it extends as the minimum (or maximum):* nearest smaller / greater element with
a monotonic stack.

| Problem | Use |
|---|---|
| 84 Largest Rectangle in Histogram | width × height per bar |
| 85 Maximal Rectangle | a histogram per row |
| 907 Sum of Subarray Minimums, 2104 Sum of Subarray Ranges | count the subarrays in which each element is the minimum |
| 739 Daily Temperatures, 496 / 503 Next Greater Element | the distance to the next greater |
| 42 Trapping Rain Water | the stack variant of that problem |
| 1856 Maximum Subarray Min-Product | minimum × range sum |

Rule of thumb for ties: use a strict comparison on one side and a non-strict one on the other, so that equal
elements are not counted twice or missed.

## Edge cases

- A single bar; bars of height 0.
- All bars equal.
- Strictly rising or falling histograms (the stack fills up, or empties at every step).
- Bars left on the stack at the end.

## Related problems

- 85 Maximal Rectangle, 42 Trapping Rain Water, 907 Sum of Subarray Minimums, 739 Daily Temperatures.
