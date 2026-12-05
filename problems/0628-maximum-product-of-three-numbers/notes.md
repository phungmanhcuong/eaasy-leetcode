## The task

Return the largest product of any three numbers of an array (which may contain negative numbers and zeros).

## Background

**Signs decide.** With only non-negative numbers the answer is the product of the three largest. Negative
numbers add exactly one alternative: **two negatives multiply to a positive**, so the two most negative numbers
together with the largest number can win.

**Only two candidates ever need to be compared:**

```text
(a)  the three largest values
(b)  the two smallest values × the largest value
```

*Why nothing else:* in a best triple, look at how many factors come from the "small end". Zero of them: (a).
Two of them: their product is largest when they are the two smallest (most negative), and the third factor
should be the largest: (b). One or three small-end factors can always be exchanged for a candidate of type (a)
or (b) that is at least as good (for example, when all numbers are negative, the three *largest*, those closest
to zero, give the least negative product: that is (a) again).

**No sorting needed.** The candidates use just five numbers: the three largest and the two smallest. One pass
with five variables finds them (the top-k-with-variables technique of problem 414), O(n) instead of
O(n log n).

**Overflow.** Values are at most 1000 in absolute value here, so the product is at most 10⁹ and fits in 32
bits; with larger inputs use 64-bit arithmetic.

**The same reasoning for subarray products** (problem 152) keeps both the largest and the smallest product
ending at each position, because a negative factor swaps their roles.

## Approaches

### 1. One pass tracking the three largest and the two smallest values

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked for linear time.

<!-- code: five_extremes -->

### 2. Sort; the answer is the product of the last three or of the first two with the last

**Complexity.** O(n log n) time.

**Choose it when** asked this question: two lines, and the case analysis is visible.

<!-- code: sort_and_compare -->

## The general form

*Extreme products: keep the largest and the smallest candidates, because negatives flip them.*

- 628 Maximum Product of Three Numbers (three largest vs two smallest and the largest).
- 152 Maximum Product Subarray (running maximum and minimum product).
- 1464 Maximum Product of Two Elements in an Array, 1913 Maximum Product Difference Between Two Pairs (top two
  and bottom two).
- 2233 / 1567 (sign bookkeeping along an array).
- 414 Third Maximum Number (the same "few variables" selection).

## Edge cases

- All numbers negative (the three closest to zero).
- Exactly two large negatives.
- Zeros (a zero can rescue an otherwise negative product).
- Exactly three numbers.

## Related problems

- 152 Maximum Product Subarray, 414 Third Maximum Number, 1464, 1913.
