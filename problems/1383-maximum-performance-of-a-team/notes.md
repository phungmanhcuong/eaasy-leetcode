## The task

Pick at most `k` engineers. A team's performance is (sum of their speeds) × (the **lowest** efficiency among
them). Return the best possible performance modulo 10⁹ + 7.

## Background

**Fix who has the lowest efficiency.** If engineer `x` is the least efficient member, the team's efficiency
is `efficiency[x]`, and every other member must be at least that efficient. Then we simply want the fastest
`k − 1` others among those more efficient engineers.

**Go through engineers from most to least efficient.** When we reach engineer `x`, everyone seen so far is
at least as efficient. Keep the `k` largest speeds seen so far in a **min-heap** (drop the slowest when there
are more than `k`), with their running sum. Then `sum × efficiency[x]` is the best team in which `x` is the
least efficient. Take the maximum over all `x`.

**A detail.** The heap may already have dropped `x` itself (if `x` is slow); the computed value then belongs
to a team whose lowest efficiency is at least `efficiency[x]`, so it is still achievable and never too high.

**Modulus at the end only**: compare real values (they fit in 64 bits).

**The pattern "sort by one key, keep the best of the other key in a heap"**: 857 (minimum cost to hire k
workers), 2542 (maximum subsequence score), 1499.

## Approaches

### 1. Go through engineers from most to least efficient; the current one sets the team's efficiency; keep the k largest speeds in a min-heap

**Complexity.** O(n log n) time, O(k) space.

<!-- code: sort_and_heap -->

## The general form

*Score = (sum of one quantity) × (minimum of another): sort by the second, heap on the first.*

- 1383 Maximum Performance of a Team.
- 2542 Maximum Subsequence Score.
- 857 Minimum Cost to Hire K Workers.

## Edge cases

- `k = 1`.
- A smaller team that beats a full one.
- Large products (the modulus at the end).

## Related problems

- 2542, 857.
