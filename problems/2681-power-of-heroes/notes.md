## The task

The *power* of a group of heroes is `max² · min`. Add up the power of every non-empty group, modulo 10⁹ + 7.

## Background

**Sort, then treat each number as the maximum.** If `x` is the largest in a group, the group is `x` plus any choice of the
numbers before it in sorted order.

**Who is the minimum?** Either `x` itself (the group is just `x`), giving `x³`. Or some earlier number `y`, and then any of
the numbers between `y` and `x` may join or not: `2^(gap)` groups. So we need `S = Σ y · 2^(numbers between y and x)`.

**Keeping `S` as we go.** When we move to the next number, every earlier `y` gets one more number between it and the new
maximum (its count doubles), and the old `x` joins as a new possible minimum: `S = 2S + x`. Each step adds `x² · (x + S)`.

## Approaches

### 1. Sort; for each number as the maximum, every earlier number can be the minimum of 2^(gap - 1) groups; keep that weighted sum of possible minimums as you go, and add max^2 * (max + sum)

**Complexity.** O(n log n).

<!-- code: sorted_contributions -->

## The general form

*Sums over all subsets of a function of max and min: sort, fix the max, keep a running weighted sum of minimums.*

- 2681 Power of Heroes.
- 891 Sum of Subsequence Widths.

## Edge cases

- Equal numbers.

## Related problems

- 891.
