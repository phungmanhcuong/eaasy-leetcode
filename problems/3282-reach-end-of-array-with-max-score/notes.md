## The task

Start at index 0 and jump forward until the last index. A jump from `i` to `j` scores `(j − i) · nums[i]`. Return the largest total score.

## Background

**Think per step.** A jump from `i` to `j` is like `j − i` single steps, each scoring `nums[i]`. So for each step we want the biggest number we
could be standing on. Stay on the biggest number seen so far and only jump when a bigger one appears.

So the answer is the sum of the running maximum over all indexes except the last.

## Approaches

### 1. Each step from i costs nums[i] per index passed; so keep using the biggest number seen so far and jump only when a bigger one appears; the total is the sum of the running maximum over all indexes except the last

**Complexity.** O(n).

<!-- code: jump_to_bigger -->

## The general form

*Scores of "length × value": split into unit steps; each step takes the best value so far.*

- 3282 Reach End of Array With Max Score.
- 2944 Minimum Number of Coins for Fruits.

## Edge cases

- One number (0).

## Related problems

- 2944.
