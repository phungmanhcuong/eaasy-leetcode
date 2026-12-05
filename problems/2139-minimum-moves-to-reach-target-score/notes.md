## The task

Start at 1. One move adds 1, or doubles the number (at most `maxDoubles` times). Return the fewest moves to reach
`target`.

## Background

**Work backwards from the target.** Going backwards, a double becomes a halving and +1 becomes −1.

**Use the doubles where they save most.** Halving a big number removes many more steps than halving a small one, so
spend the doubles on the largest numbers, which are the first ones you meet when going backwards. When the number is odd
it cannot be a double, so subtract 1 first. When the doubles run out, count down to 1 one step at a time, which takes
`target − 1` moves (this also keeps the loop short for big targets).

## Approaches

### 1. Go backwards from target to 1: halve when the number is even and doubles are left, otherwise subtract 1; once doubles run out, the rest is target - 1 single steps

**Complexity.** O(min(maxDoubles, log target)).

<!-- code: backwards_halving -->

## The general form

*Reach a target with +1 and ×2: work backwards and halve as early as possible.*

- 2139 Minimum Moves to Reach Target Score.
- 991 Broken Calculator.

## Edge cases

- No doubles allowed.
- A huge target with few doubles.

## Related problems

- 991.
