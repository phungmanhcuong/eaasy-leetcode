## The task

The string has equally many `[` and `]`. Swapping any two characters counts as one move. Return the fewest swaps to
make the brackets balanced.

## Background

**Count the `]` that cannot be matched** while scanning left to right. Matched pairs can be ignored; what is left
looks like `]]]…[[[`. Swapping the first `]` with the last `[` fixes **two** unmatched pairs at once. So the answer
is `ceil(unmatched / 2)`.

## Approaches

### 1. Scan with a balance counter; count the ']' that have no '[' to match; each swap fixes two of them, so the answer is (unmatched + 1) / 2

**Complexity.** O(n) time, O(1) space.

<!-- code: unmatched_closes -->

## The general form

*Bracket fixing: match greedily and count what is left over.*

- 1963 Minimum Number of Swaps to Make the String Balanced.
- 921 Minimum Add to Make Parentheses Valid.
- 1541 Minimum Insertions to Balance a Parentheses String.

## Edge cases

- Already balanced (0).

## Related problems

- 921, 1541.
