## The task

A *square streak* is a group of at least 2 numbers from the array that, when sorted, each equal the square of the one
before (like 2, 4, 16). Return the size of the longest one, or −1.

## Background

**Follow the chain.** Put the numbers in a set. From each number, keep squaring as long as the square is in the set.
Squares grow very fast, so every chain is short (at most about 5 steps for numbers up to 10⁵).

## Approaches

### 1. Put the numbers in a set; from each number keep squaring while the square is in the set, and count the steps; the longest chain of at least 2 wins

**Complexity.** O(n log log max).

<!-- code: square_chains -->

## The general form

*Chains with a fixed rule (x → x², x → x + 1): follow them through a set.*

- 2501 Longest Square Streak in an Array.
- 128 Longest Consecutive Sequence.

## Edge cases

- No square pairs (−1).
- Squares that overflow 32 bits.

## Related problems

- 128.
