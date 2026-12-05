## The task

An index `i` is *good* if the `k` numbers just before it never go up, and the `k` numbers just after it never go down
(`i` itself is not part of either). Return all good indexes.

## Background

**Run lengths from both sides,** as in [problem 2100](../2100-find-good-days-to-rob-the-bank/README.md). From the left,
the length of the non-increasing run ending at each index. From the right, the length of the non-decreasing run starting
at each index. Index `i` is good when the run ending at `i − 1` and the run starting at `i + 1` are both at least `k`.

## Approaches

### 1. Count, for each index, how long the non-increasing run ending just before it is, and how long the non-decreasing run starting just after it is; an index is good when both are at least k

**Complexity.** O(n).

<!-- code: runs_both_sides -->

## The general form

See [problem 2100](../2100-find-good-days-to-rob-the-bank/README.md): "sorted for k steps on each side": run lengths
from both ends.

- 2420 Find All Good Indices.
- 2100 Find Good Days to Rob the Bank.

## Edge cases

- No good index (empty list).

## Related problems

- 2100.
