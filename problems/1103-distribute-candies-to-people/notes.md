## The task

Candies are handed to `n` people in a row: 1 to the first, 2 to the second, …, `n` to the last, then
`n + 1` to the first again, and so on, each gift one larger than the previous. The final gift is whatever
remains. Return how many candies each person gets.

## Background

**Simulation is fast enough.** The gifts are 1, 2, 3, …; after `k` gifts `k(k + 1)/2` candies are gone, so
the number of gifts is about `√(2 · candies)`: at most ~45,000 for 10⁹ candies. A direct loop with a
circular index is the intended solution.

**The partial last gift.** Give `min(gift, remaining)`.

**Closed form (O(n)).** Let `k` be the number of **complete** gifts: the largest `k` with
`k(k + 1)/2 ≤ candies` (from the quadratic formula). With `rounds = k // n` full rounds, person `i`
(0-based) receives the arithmetic progression `i + 1, i + 1 + n, i + 1 + 2n, …`; the first `k mod n` people
get one more term, and the next person gets the remainder. Worth knowing as the answer to "what if candies
were 10¹⁸?".

**Triangular numbers.** `1 + 2 + … + k = k(k + 1)/2` appears in 441 (arranging coins), 829 (consecutive
numbers sum), 1010-style pair counts, 2485 (pivot integer).

## Approaches

### 1. Hand out 1, 2, 3, ... candies in turn until none are left (the last gift may be smaller)

**Complexity.** O(√candies) steps.

<!-- code: simulate -->

## The general form

*Processes with gifts 1, 2, 3, …: about √(2N) steps, or triangular-number formulas.*

- 1103 Distribute Candies to People.
- 441 Arranging Coins (largest k with k(k+1)/2 ≤ n).
- 829 Consecutive Numbers Sum.
- 2485 Find the Pivot Integer.

## Edge cases

- Fewer candies than the first round needs (later people get 0).
- A partial last gift.
- One person (everything).

## Related problems

- 441 Arranging Coins, 829, 135 Candy.
