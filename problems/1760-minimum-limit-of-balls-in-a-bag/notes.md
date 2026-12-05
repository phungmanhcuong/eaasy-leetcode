## The task

Each operation splits one bag of balls into two bags. After at most `maxOperations` operations, the *penalty*
is the size of the largest bag. Return the smallest possible penalty.

## Background

**Check one limit at a time.** "Can every bag end at most `L` balls?" A bag of `x` balls must be cut into
`ceil(x / L)` pieces, which takes `ceil(x / L) − 1 = (x − 1) / L` cuts (rounded down). Add them up and compare
with `maxOperations`.

**If limit `L` works, any bigger limit works too.** So binary search for the smallest one.

This is the "binary search on the answer" pattern from
[problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md).

## Approaches

### 1. Binary search the largest bag size allowed; a bag of x balls needs (x - 1) / limit splits to get every part down to the limit

**Complexity.** O(n log max) time, O(1) space.

<!-- code: search_bag_size -->

## The general form

See [problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md): binary search on the answer with
a simple yes/no check.

- 1760 Minimum Limit of Balls in a Bag.
- 875 Koko Eating Bananas.
- 1011 Capacity To Ship Packages Within D Days.

## Edge cases

- No operations allowed (the largest bag).
- One big bag.

## Related problems

- 875, 1011.
