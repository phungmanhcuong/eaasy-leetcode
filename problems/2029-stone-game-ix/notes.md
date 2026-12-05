## The task

Alice and Bob take turns (Alice first) removing any stone; the removed values are added up. Whoever makes the total
divisible by 3 loses. If all stones are removed without that happening, Bob wins. Does Alice win with perfect play?

## Background

**Only remainders mod 3 matter.** Count stones with remainder 0, 1 and 2.

**Remainder-1 and remainder-2 stones.** Once the first stone is chosen, the running total's remainder forces the order:
after starting with a 1, the safe sequence is `1, 1, 2, 1, 2, …`; after a 2, it is `2, 2, 1, 2, 1, …`. A player who has
no safe stone loses.

**Remainder-0 stones** do not change the total; they just pass the turn. Pairs of them cancel out, so only their
parity matters.

- **Even number of 0s:** Alice wins exactly when both 1s and 2s exist (she starts with the rarer kind, and Bob runs
  out first).
- **Odd number of 0s:** one extra "pass" flips the turns; Alice now wins only if the counts of 1s and 2s differ by
  more than 2.

These rules can be checked against a brute-force search over small counts (as the tests do).

## Approaches

### 1. Only stone values mod 3 matter; with an even number of multiples of 3, Alice wins iff both other remainders appear; with an odd number, Alice wins iff their counts differ by more than 2

**Complexity.** O(n).

<!-- code: remainder_rule -->

## The general form

*Games on sums mod k: count by remainder, then reason about forced move sequences.*

- 2029 Stone Game IX.
- 1927 Sum Game.

## Edge cases

- One stone (Bob wins).
- Only multiples of 3.

## Related problems

- 1927.
