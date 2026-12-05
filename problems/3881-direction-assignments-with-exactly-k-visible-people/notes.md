## The task

`n` people each face left or right. The person at `pos` sees someone on the left only if that person faces left, and someone on the right only if
they face right. Count the direction choices where that person sees exactly `k` people, modulo 10⁹ + 7.

## Background

**One visible direction each.** Every other person is visible for exactly one of their two choices. So an assignment is just a choice of which `k`
of the `n − 1` others are visible: `C(n − 1, k)` ways. The person at `pos` can face either way, which doubles the count.

## Approaches

### 1. Each of the other n - 1 people is visible for exactly one of their two directions, so pick which k of them are visible (C(n - 1, k)) and let the person at pos face either way (times 2)

**Complexity.** O(k) (Java computes the binomial mod p with an inverse).

<!-- code: choose_visible -->

## The general form

*Each item has exactly one "good" choice: counting = choosing which items take it.*

- 3881 Direction Assignments with Exactly K Visible People.
- 62 Unique Paths.

## Edge cases

- `n = 1` (only `pos`, 2 ways for `k = 0`).

## Related problems

- 62.
