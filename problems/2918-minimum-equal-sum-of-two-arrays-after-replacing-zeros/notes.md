## The task

Replace every 0 in both arrays with a positive integer so that both arrays have the same sum. Return the smallest such sum, or −1.

## Background

**The smallest sum of each array.** Every 0 must become at least 1. So an array's smallest possible sum is its sum with each 0
counted as 1.

**Can it grow?** An array with a 0 can reach any bigger sum (just make one 0 bigger). An array with no 0 is stuck at its sum.

**So:** the answer is the larger of the two smallest sums, as long as the other array can grow to it. If the smaller one has no
0, it is impossible.

## Approaches

### 1. Every 0 must become at least 1, so each array's smallest possible sum is its sum plus its number of zeros; an array without zeros cannot grow; the answer is the larger smallest sum if the other array can reach it, else -1

**Complexity.** O(n + m).

<!-- code: lowest_sums -->

## The general form

*Make two totals equal with free choices: compare the lowest reachable totals and check who can still grow.*

- 2918 Minimum Equal Sum of Two Arrays After Replacing Zeros.
- 1775 Equal Sum Arrays With Minimum Number of Operations.

## Edge cases

- Neither array has a 0 (only works if the sums are already equal).

## Related problems

- 1775.
