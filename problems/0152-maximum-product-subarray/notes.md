## The task

Return the largest product of a non-empty contiguous part of an integer array. The answer fits in 32 bits.

## Background

Kadane's algorithm (problem 53) kept one number per position, the best *sum* of a subarray ending there, and
extended or restarted it. For products that state is **not enough**: multiplying by a negative number turns the
largest product into the smallest and the smallest into the largest.

```text
nums:  -2    3    -4
best product ending at each index, keeping only the maximum:   -2,  3,  ...  3 · (−4) = −12 or −4  →  −4   wrong
the real answer uses the MINIMUM at index 1:  (−2 · 3) · (−4) = 24
```

**Strengthen the state.** Keep both extremes of the products ending at the current index, `high` and `low`.
The next extremes are found among three candidates: the new value alone, `high · x`, and `low · x`.

```text
high' = max(x, high·x, low·x)        low' = min(x, high·x, low·x)
```

"When the recurrence needs more than the quantity asked for, carry more" is the general lesson (problem 124
carried an arm and recorded a bend; here the DP carries a minimum to produce a maximum).

**A structural view.** Zeros cut the array into blocks; a subarray with a zero has product 0. Inside a zero-free
block, absolute values only grow with length, so the best subarray is the whole block if its number of negatives
is even, and otherwise the block **without its prefix up to the first negative or without its suffix from the
last negative**. Every such candidate is a prefix product or a suffix product of the block. So the answer is the
maximum over all running products taken from the left and from the right, restarting after each zero.

## Approaches

### 1. Largest and smallest product ending at each index

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question; it is the DP that generalises (for example to "with at most one
deletion").

<!-- code: min_max_ending_here -->

### 2. Running products from the left and from the right

**Complexity.** Time O(n), space O(1).

**Choose it when** you want the argument by structure (blocks between zeros, parity of negatives); short, and a
good check on approach 1.

> [!NOTE]
> The intermediate products stay within 32 bits only because the statement guarantees it for every prefix and
> suffix. With arbitrary inputs use 64-bit values or big integers.

<!-- code: prefix_suffix_products -->

## The general form

See the Kadane table in [problem 53](../0053-maximum-subarray/README.md). Other DPs that must track **both
extremes** because an operation can flip them:

- 152 Maximum Product Subarray (negative factors).
- 1567 Maximum Length of Subarray With Positive Product (lengths of the best positive / negative runs).
- 1594 Maximum Non Negative Product in a Matrix (grid paths, min and max per cell).
- 241 / 2019-style expression problems with subtraction: the best of a difference needs the worst of its right
  side.

## Edge cases

- Zeros (they split the array; 0 itself can be the answer).
- A single negative number.
- An odd number of negatives in a block.
- All values negative.

## Related problems

- 53 Maximum Subarray, 238 Product of Array Except Self, 1567 Maximum Length of Subarray With Positive Product,
  713 Subarray Product Less Than K.
