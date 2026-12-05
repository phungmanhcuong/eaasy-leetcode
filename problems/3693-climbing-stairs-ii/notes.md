## The task

You start at step 0. From step `i` you may jump to `i + 1`, `i + 2` or `i + 3`. Landing on step `j` costs `costs[j − 1] + (j − i)²`. Return the least
cost to reach step `n`.

## Background

**Step-by-step DP.** The cheapest way to step `i` comes from one of the three steps below it, plus the landing cost and the jump length squared.

## Approaches

### 1. best[i] = cheapest way to stand on step i; you reach i from i - 1, i - 2 or i - 3, paying the cost of step i plus the jump length squared

**Complexity.** O(n).

<!-- code: last_three_steps -->

## The general form

*Stairs with a few jump sizes: DP over the step, looking back a fixed distance.*

- 3693 Climbing Stairs II.
- 746 Min Cost Climbing Stairs.

## Edge cases

- One step.

## Related problems

- 746.
