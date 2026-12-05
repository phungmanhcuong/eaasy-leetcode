## The task

A number is *numerically balanced* if every digit `d` in it appears exactly `d` times (so 0 can never appear).
Return the smallest balanced number strictly greater than `n` (`n ≤ 10⁶`).

## Background

**Balanced numbers are close together.** The answer for the largest input is 1,224,444, so counting upwards from
`n + 1` and checking each number's digit counts finishes quickly.

**Another way:** list every balanced number up to 1,224,444 once (there are only about a hundred) and pick the first
one above `n`.

## Approaches

### 1. Check n + 1, n + 2, ... until a balanced number appears; the answer is never above 1,224,444, so this stays small

**Complexity.** O(answer − n) checks of at most 7 digits.

<!-- code: check_upwards -->

## The general form

*Small answer space: walk upwards and test each candidate.*

- 2048 Next Greater Numerically Balanced Number.
- 556 Next Greater Element III.

## Edge cases

- `n = 0` (answer 1).
- The largest input.

## Related problems

- 556.
