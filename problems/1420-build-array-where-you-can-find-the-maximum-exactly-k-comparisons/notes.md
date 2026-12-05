## The task

Scanning an array from left to right, the *search cost* is how many times a new largest value appears. Count
the arrays of length `n` with values in `1 … m` whose search cost is exactly `k`, modulo 10⁹ + 7.

## Background

**What matters while building the array left to right?** Only the largest value so far (`mx`) and the cost
so far (`c`). Adding a new number `x`:

- `x ≤ mx`: the maximum and the cost stay the same. There are `mx` such choices.
- `x > mx`: `x` becomes the new maximum and the cost grows by 1.

So, writing `ways[mx][c]` for the current length:

```text
new[mx][c] = ways[mx][c] · mx  +  sum over j < mx of ways[j][c − 1]
```

The sum is a running prefix sum while `mx` increases, so each step is O(1): O(n · m · k) total.

**Start.** The first number is always a new maximum: `ways[mx][1] = 1` for every `mx`.

**Related:** 1866 (count arrangements with k visible sticks), 629, 1735.

## Approaches

### 1. ways[len][max][cost]: the next number either stays at most max (max choices, same cost) or becomes a new max (cost + 1); prefix sums keep it fast

**Complexity.** O(n · m · k) time, O(m · k) space.

<!-- code: dp_len_max_cost -->

## The general form

*Count arrays by a property that depends on the running maximum: DP over (length, max so far, property).*

- 1420 Build Array Where You Can Find The Maximum Exactly K Comparisons.
- 1866 Number of Ways to Rearrange Sticks With K Sticks Visible.
- 629 K Inverse Pairs Array.

## Edge cases

- `k = 0` (impossible).
- `k > m` (impossible).
- `k = n = m` (only `1, 2, …, n`).

## Related problems

- 1866, 629.
