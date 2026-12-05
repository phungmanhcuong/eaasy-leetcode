## The task

`k` times: pick a number, add it to your score, remove it and put back that number plus 1. Return the highest score.

## Background

**Always pick the largest.** It comes back one bigger, so it stays the largest. The score is
`m + (m + 1) + … + (m + k − 1) = m·k + k(k − 1)/2`.

## Approaches

### 1. Always pick the largest number; it grows by 1 each time, so the score is m + (m + 1) + ... + (m + k - 1)

**Complexity.** O(n).

<!-- code: pick_max_k_times -->

## The general form

*Repeated picks that make the picked item better: keep picking the same best item.*

- 2656 Maximum Sum With Exactly K Elements.
- 2530 Maximal Score After Applying K Operations.

## Edge cases

- `k = 1`.

## Related problems

- 2530.
