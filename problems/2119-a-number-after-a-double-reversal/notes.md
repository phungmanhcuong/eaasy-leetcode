## The task

Reverse the digits of `num` (leading zeros disappear), then reverse the result again. Is it `num` again?

## Background

**Only trailing zeros get lost.** The first reversal turns them into leading zeros, which disappear. Everything else
comes back. So the answer is yes unless the number ends in 0, with 0 itself as the exception.

## Approaches

### 1. Reversing twice only loses the trailing zeros, so the number survives unless it ends in 0 (and is not 0 itself)

**Complexity.** O(1).

<!-- code: trailing_zero -->

## The general form

*Think about what an operation can lose before simulating it.*

- 2119 A Number After a Double Reversal.
- 7 Reverse Integer.

## Edge cases

- 0.

## Related problems

- 7.
