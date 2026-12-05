## The task

Pick three numbers (different positions) whose sum is divisible by 3. Return the largest such sum, or 0 if there is none.

## Background

**Only remainders decide divisibility.** Three remainders add up to a multiple of 3 exactly for the patterns (0,0,0), (1,1,1), (2,2,2) and (0,1,2). For
each pattern, the best picks are the largest numbers with those remainders.

## Approaches

### 1. A sum of three numbers is divisible by 3 when their remainders are (0,0,0), (1,1,1), (2,2,2) or (0,1,2); keep the three largest numbers of each remainder and try those four patterns

**Complexity.** O(n log n).

<!-- code: remainder_groups -->

## The general form

*Divisibility of a small sum: group by remainder and try the few remainder patterns.*

- 3780 Maximum Sum of Three Numbers Divisible by Three.
- 1262 Greatest Sum Divisible by Three.

## Edge cases

- No valid triple (0).

## Related problems

- 1262.
