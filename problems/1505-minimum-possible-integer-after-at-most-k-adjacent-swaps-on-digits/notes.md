## The task

You may swap two **neighbouring** digits of `num` at most `k` times. Return the smallest number you can make
(leading zeros are allowed).

## Background

**Fill the result from the left, greedily.** The first digit matters most. So, for the first position, pick
the **smallest digit** that can be brought to the front with the swaps you still have. Moving a digit from
position `p` to the front costs `p` swaps (it passes every digit in front of it). Then repeat for the next
position with the remaining digits and the remaining swaps.

**Which copy of a digit?** Always its leftmost remaining copy: it is the cheapest to move.

**The slow part: positions shift.** Once some digits have been moved to the front, the others move. The cost
of a digit is "how many digits are still in front of it" = its original position minus the number of
digits **before it that were already moved out**. A Fenwick tree (binary indexed tree) counts those in
O(log n).

**Size.** For each of `n` positions, try at most 10 digits, each with an O(log n) count: about
3 · 10⁴ · 10 · 15 steps.

**Related:** 316 (smallest subsequence), 402 (remove k digits), 1850.

## Approaches

### 1. For each output position, take the smallest digit whose next copy can be moved to the front within k swaps; a Fenwick tree counts how many earlier digits were already moved out

**Complexity.** O(n · 10 · log n) time, O(n) space.

<!-- code: greedy_with_fenwick -->

## The general form

*Smallest result built digit by digit, with a cost per choice: greedy from the left; a Fenwick tree keeps the
shifting positions cheap to count.*

- 1505 Minimum Possible Integer After at Most K Adjacent Swaps On Digits.
- 402 Remove K Digits.
- 1850 Minimum Adjacent Swaps to Reach the Kth Smallest Number.

## Edge cases

- `k = 0` (unchanged).
- `k` large enough to sort completely.
- Zeros moving to the front.

## Related problems

- 402, 1850.
