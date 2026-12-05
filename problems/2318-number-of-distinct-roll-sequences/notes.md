## The task

Roll a 6-sided die `n` times. Count the sequences where every two neighbouring rolls have greatest common divisor 1, and
equal values are at least 3 rolls apart (so a value never repeats within two steps). Return the count modulo 10⁹ + 7.

## Background

**Only the last two rolls matter** for what may come next: the next roll must be coprime with the last one, and differ
from both of the last two. So keep a table `dp[a][b]` = the number of valid sequences ending with `a` then `b`, and extend
it `n − 2` times. There are only 36 states and 6 choices each.

## Approaches

### 1. dp[a][b] = number of valid sequences so far ending with ... a, b; the next value c must have gcd(b, c) = 1, c != b and c != a; repeat n times

**Complexity.** O(n · 6³).

<!-- code: last_two_dp -->

## The general form

*Sequences with rules on the last few items: DP whose state is those last items.*

- 2318 Number of Distinct Roll Sequences.
- 1223 Dice Roll Simulation.

## Edge cases

- One roll (6).

## Related problems

- 1223.
