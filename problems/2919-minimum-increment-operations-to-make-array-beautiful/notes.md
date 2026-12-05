## The task

One operation adds 1 to a number. Make every subarray of length 3 or more contain a number at least `k`. Return the fewest
operations.

## Background

**Only windows of 3 matter.** If every window of 3 has a big number, so does every longer subarray.

**Which numbers to raise?** Picture the raised numbers (those made at least `k`). Two neighbouring raised numbers may have at most
2 numbers between them, or a window of 3 would be missed.

**DP.** Let `dp[i]` be the cheapest cost where `nums[i]` is raised and everything before it is covered. The previous raised
number is one of the 3 before `i`, so

```text
dp[i] = max(0, k - nums[i]) + min(dp[i-1], dp[i-2], dp[i-3])
```

At the end, one of the last three must be raised. Only three values need to be kept.

## Approaches

### 1. Every window of 3 needs a number at least k; dp[i] = cheapest cost where nums[i] is raised to k and every window before it is covered; the previous raised number is one of the 3 before it

**Complexity.** O(n).

<!-- code: three_states -->

## The general form

*"Every window of length w must contain a chosen item": DP on the last chosen position; the previous one is at most w back.*

- 2919 Minimum Increment Operations to Make Array Beautiful.
- 198 House Robber.

## Edge cases

- Exactly 3 numbers (one of them must be raised).
- Numbers already at least `k` (cost 0 to pick them).

## Related problems

- 198.
