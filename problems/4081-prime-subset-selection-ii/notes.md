## The task

Pick different primes up to `n` with total at most `s`: first make the total as large as possible, then use as few primes as possible, then make the
sorted list as small as possible (compared from the first number). Return the list (empty if nothing fits).

## Background

**Subset-sum DP from the back.** `fewest[i][t]` = the fewest primes, chosen from the `i`-th prime onwards, that add up to exactly `t`. The best total is
the largest `t ≤ s` that can be made.

**Rebuilding the smallest list.** Go through the primes from the smallest. Take a prime whenever the rest of the sum can still be made with one prime
fewer from the later primes; this keeps the count at the minimum. Taking a smaller prime when possible makes the list smaller than any list that
skips it, because its first difference would be bigger.

## Approaches

### 1. fewest[i][t] = fewest primes from the i-th prime on that add up to exactly t; take the largest reachable t up to s, then rebuild from the smallest prime up, taking a prime whenever the rest can still be finished with the fewest primes (taking smaller primes first gives the smallest list)

**Complexity.** O(P · s), with `P ≤ 168` primes up to 1000.

<!-- code: fewest_then_smallest -->

## The general form

*Subset sum with tie-breaks: a DP from the back, then a greedy rebuild from the front.*

- 4081 Prime Subset Selection II.
- 416 Partition Equal Subset Sum.

## Edge cases

- `s < 2` (empty list).
- One big prime beats several small ones (fewest primes wins the tie on sum).

## Related problems

- 4079, 416.
