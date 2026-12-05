## The task

The array is sorted. One operation removes two numbers `nums[i] < nums[j]`. Return the shortest length you can reach.

## Background

**Each removal needs two different values.** So this is a pairing puzzle: pair up numbers that are not equal.

- If one value appears `f` times and that is more than half of the array, the other `n − f` numbers can each pair with one
  copy, and `f − (n − f) = 2f − n` copies are left over.
- Otherwise every number can find a different partner. All of them pair up, except one when `n` is odd.

## Approaches

### 1. Each removal takes two different values; if one value fills more than half the array, its extra copies stay (2f - n); otherwise everything pairs up except one number when n is odd

**Complexity.** O(n).

<!-- code: biggest_group -->

## The general form

*Pair up items that must differ: only the biggest group matters.*

- 2856 Minimum Array Length After Pair Removals.
- 1953 Maximum Number of Weeks for Which You Can Work.

## Edge cases

- All numbers equal (nothing can be removed).

## Related problems

- 1953.
