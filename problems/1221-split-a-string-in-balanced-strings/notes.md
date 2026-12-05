## The task

A string of `L` and `R` is *balanced* if it has equally many of each. Split a balanced string into the
**maximum number** of balanced substrings.

## Background

**Cut as early as possible.** Keep a running balance (`R` = +1, `L` = −1). Every time the balance returns
to 0, the piece since the last cut is balanced: cut there.

**Why greedy is optimal.** A cut can only be made where the prefix is balanced (each piece is balanced, so
every prefix made of whole pieces is balanced). The positions with prefix balance 0 are therefore the
**only** possible cut points, and cutting at all of them is allowed: the pieces between consecutive zeros
are balanced. So the answer is simply the number of zeros of the balance.

**Not a bracket problem.** `L` and `R` need not nest: `LR` and `RL` are both balanced; only the counts
matter. Hence a counter, never a stack.

**The balance view** of two-symbol strings: 1021 (primitive parentheses decomposition: the same cut
points), 525 (longest subarray with equal 0s and 1s: equal prefix balances), 696 (count binary
substrings), 2609.

## Approaches

### 1. Running balance (+1 for R, -1 for L); cut every time it returns to zero

**Complexity.** O(n) time, O(1) space.

<!-- code: cut_at_zero_balance -->

## The general form

*Decompose a sequence at the zeros of a running balance:*

- 1221 Split a String in Balanced Strings.
- 1021 Remove Outermost Parentheses.
- 525 Contiguous Array.
- 696 Count Binary Substrings.

## Edge cases

- The whole string is the only balanced piece (`LLLLRRRR`).
- Alternating letters (a cut after every pair).

## Related problems

- 1021, 525, 696.
