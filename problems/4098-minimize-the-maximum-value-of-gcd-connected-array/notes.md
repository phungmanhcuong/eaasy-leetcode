## The task

Build an increasing array of `n` positive numbers where neighbours share a factor (gcd above 1) and `nums[index] = value`. Return the smallest
possible last number, or −1.

## Background

**Steps of at least 2.** Two numbers in a row (like 7 and 8) never share a factor, so neighbours differ by at least 2. The tightest chain is even
numbers: 2, 4, 6, … (and 1 cannot be used at all).

**Before the fixed value.** We need `index` numbers below `value`.

- Even `value`: use 2, 4, …, `value`: room for `value / 2` numbers in total.
- Odd `value` with smallest prime factor `p`: the number before it must share a factor, and the biggest even one doing that is `value − p` (also a
  multiple of `p`). So use 2, 4, …, `value − p`, then `value`: room for `(value − p)/2 + 1` numbers. If `value` is prime, that is just 1.

**After it.** Even `value`: add 2 each time. Odd `value`: the next number must share a factor, so it is at least `value + p` (even), and then add 2
each time. The last number can pass 2³¹, so use 64-bit integers.

## Approaches

### 1. Neighbours must differ by at least 2 (consecutive numbers share no factor), so even numbers are the tightest chain; before the fixed value, an even value needs index + 1 <= value / 2 and an odd value with smallest prime p needs index <= (value - p) / 2; after it, add 2 per step, except an odd value whose first step must be its smallest prime p

**Complexity.** O(√value) to find the smallest prime factor.

<!-- code: evens_and_smallest_prime -->

## The general form

*Tightest chains under a gcd rule: even numbers, plus one bridge through the smallest prime factor.*

- 4098 Minimize the Maximum Value of GCD-Connected Array.
- 1863 Sum of All Subset XOR Totals.

## Edge cases

- `value = 1` (−1).
- A prime `value` that is not first (−1).

## Related problems

- 2709.
