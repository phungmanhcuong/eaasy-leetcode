## The task

For each group size, find the smallest index `j` such that `elements[j]` divides the group size, or −1.

## Background

**Mark multiples, like a sieve.** Go through the elements in index order. For each new value `e`, mark every multiple of `e` up to the largest
group, unless that multiple already has an owner (an earlier index wins). A repeated value is skipped, since its first index already did the
work. The total work is at most `M · (1 + 1/2 + 1/3 + …)`, about `M log M`.

## Approaches

### 1. For each element value (first time it appears, in index order), mark every multiple of it up to the largest group with that index if it has none yet; each group then reads its own entry

**Complexity.** O(M log M + n + m), with `M` the largest group.

<!-- code: mark_multiples -->

## The general form

*"Which items divide each query value?": loop over multiples of each item (harmonic sum).*

- 3447 Assign Elements to Groups with Constraints.
- 204 Count Primes.

## Edge cases

- An element equal to 1 (divides everything).
- Repeated elements.

## Related problems

- 204.
