## The task

The array is a circle. One operation adds or subtracts 1 from a number. Make every circular window of length `k` have the
same sum, with the fewest operations.

## Background

**Neighbouring windows differ in two numbers.** Moving a window by one place drops `arr[i]` and adds `arr[i + k]`. Equal
sums therefore mean `arr[i] = arr[i + k]` for every `i` (around the circle).

**Which indexes end up tied together?** Stepping by `k` around a circle of length `n` reaches exactly the indexes with the
same remainder mod `gcd(n, k)`. So the array splits into `gcd(n, k)` groups, and each group must become one value.

**Each group meets at its median**, which minimises the total steps.

## Approaches

### 1. Equal sums of every circular window of length k force arr[i] = arr[i + k]; on a circle of length n that ties together indexes in steps of gcd(n, k); make each group equal at its median

**Complexity.** O(n log n).

<!-- code: groups_by_gcd -->

## The general form

*Stepping by k around a circle of n: the groups are the remainders mod gcd(n, k).*

- 2607 Make K-Subarray Sums Equal.
- 189 Rotate Array.

## Edge cases

- `k` divides `n`.
- `k` and `n` share no factor (one group).

## Related problems

- 189.
