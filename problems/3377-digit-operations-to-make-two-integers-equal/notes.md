## The task

`n` and `m` have the same number of digits. One step raises one digit by 1 (not a 9) or lowers one digit by 1 (not a 0). The number may never
be prime, including at the start. The cost is the sum of every value `n` takes along the way, including the start and the end. Return the least
cost, or −1.

## Background

**A shortest path on numbers.** Each number below `10^digits` is a node; one-digit changes are edges. Entering a node costs its value. Dijkstra
finds the cheapest route, skipping primes (a sieve marks them).

## Approaches

### 1. Every number with the same digit count is a node; changing one digit by 1 is an edge; the cost of a path is the sum of all numbers visited, so run Dijkstra with the node's value as the cost of entering it, never stepping onto a prime

**Complexity.** O(V log V · d) for `V = 10^d` numbers.

<!-- code: number_dijkstra -->

## The general form

*Transform one number into another step by step with costs: Dijkstra over the numbers.*

- 3377 Digit Operations to Make Two Integers Equal.
- 752 Open the Lock.

## Edge cases

- `n` or `m` prime (−1).
- `n = m` (cost `n`).

## Related problems

- 752.
