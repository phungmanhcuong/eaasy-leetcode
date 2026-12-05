## The task

Split the players into teams of two so that every team has the same total skill. Return the sum of each team's skill
product, or −1 if this is impossible.

## Background

**The pairing is forced.** The weakest player's partner must bring the total up to the common value, and that only works
with the strongest player (anyone weaker would leave a team without enough skill). So sort, pair the ends, move inwards,
and check that every pair has the same sum.

## Approaches

### 1. Every team must have skill total / (n / 2); after sorting, the weakest must team with the strongest, and so on inwards; fail if any pair has the wrong sum, otherwise add up the products

**Complexity.** O(n log n).

<!-- code: pair_ends -->

## The general form

*Pairs with an equal sum: sort and pair the ends.*

- 2491 Divide Players Into Teams of Equal Skill.
- 1877 Minimize Maximum Pair Sum in Array.

## Edge cases

- Two players (one team).
- A pair with the wrong sum (−1).

## Related problems

- 1877.
