## The task

Bob breaks `n` locks one after another. His energy starts at 0 and grows by `X` each minute (`X` starts at 1). When his energy reaches a lock's
strength, he breaks it; his energy resets to 0 and `X` grows by `k`. Return the least total time.

## Background

**Only the order matters.** `X` depends only on how many locks are already broken, so the time for a lock is `ceil(strength / X)`.

**Bitmask DP.** With at most 8 locks, `best[mask]` is the least time to break the locks in `mask`. Try each next lock.

## Approaches

### 1. At most 8 locks, so try orders with a bitmask DP: the energy gain X only depends on how many locks are already broken (X = 1 + k * count), and breaking a lock of strength s takes ceil(s / X) minutes

**Complexity.** O(2ⁿ · n).

<!-- code: lock_order -->

## The general form

*Best order of a few tasks whose cost depends on how many are done: bitmask DP.*

- 3376 Minimum Time to Break Locks I.
- 1986 Minimum Number of Work Sessions to Finish the Tasks.

## Edge cases

- One lock.

## Related problems

- 1986.
