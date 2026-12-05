## The task

The largest element of the array is unique. Return its index if it is **at least twice as large as every
other element**, otherwise −1.

## Background

**Only the runner-up matters.** If the maximum is at least twice the **second largest** value, it is at least
twice every smaller value as well. So the question needs just two numbers: the maximum (with its index) and the
second maximum.

**Tracking the top two in one pass.** For each element:

```text
x > max      → second = max;  max = x          (the old champion is demoted)
x > second   → second = x
```

Forgetting the demotion in the first branch is the standard bug (`[1, 10, 6]` would be handled, `[6, 10, 1]`
would lose the 6). The second branch must be an `else`: an element that became the maximum must not also be
recorded as the runner-up.

**Two passes** are just as fast asymptotically: find the maximum, then compare it with every other element.

**Generalising.** Top two is a special case of top `k`: fixed variables for small `k` (414 third maximum, 628
three largest and two smallest), a heap of size `k` in general (215, 703).

## Approaches

### 1. One pass tracking the largest and the second largest value

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: max_and_second -->

### 2. Find the maximum, then check every other element against it

**Complexity.** O(n) time, two passes.

**Choose it when** clarity is preferred.

<!-- code: max_then_verify -->

## The general form

*Keep the best few values while scanning:*

- 747 Largest Number At Least Twice of Others (top 2).
- 414 Third Maximum Number (top 3, distinct).
- 628 Maximum Product of Three Numbers (top 3 and bottom 2).
- 1464 Maximum Product of Two Elements in an Array.
- 215 Kth Largest Element (heap or quickselect).

## Edge cases

- Zeros (any maximum is at least twice 0).
- Exactly twice the runner-up (accepted: "at least").
- The runner-up before or after the maximum.
- Two elements.

## Related problems

- 414 Third Maximum Number, 628 Maximum Product of Three Numbers, 1464, 215.
