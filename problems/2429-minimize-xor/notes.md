## The task

Find `x` with the same number of 1-bits as `num2` such that `x XOR num1` is as small as possible.

## Background

**Cancel the big bits.** A 1 in `x` where `num1` also has a 1 turns that bit off in the XOR. Bigger bits matter more, so
place `x`'s 1s on `num1`'s highest 1-bits first.

**Leftover 1s** must go where `num1` has a 0, and there they add to the XOR. Put them on the lowest such bits, where they
add the least.

## Approaches

### 1. x must have as many 1-bits as num2; to make x XOR num1 small, put x's 1s on num1's highest 1-bits first (they cancel), and any 1s left over on num1's lowest 0-bits

**Complexity.** O(32).

<!-- code: match_high_bits -->

## The general form

*Make a value small or large bit by bit: decide the highest bits first.*

- 2429 Minimize XOR.
- 421 Maximum XOR of Two Numbers in an Array.

## Edge cases

- `num2` has fewer 1-bits than `num1`.
- `num2` has more 1-bits than `num1`.

## Related problems

- 421.
