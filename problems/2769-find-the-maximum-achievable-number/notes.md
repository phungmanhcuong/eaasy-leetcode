## The task

One step changes `x` by ±1 and `num` by ±1 at the same time. What is the largest `x` that can become equal to `num` in at
most `t` steps?

## Background

**Each step closes the gap by at most 2**: `x` goes down by 1 and `num` goes up by 1. So the largest starting gap is `2t`.

## Approaches

### 1. Each step can move x down by 1 and num up by 1, closing the gap by 2; so the largest x is num + 2t

**Complexity.** O(1).

<!-- code: two_per_step -->

## The general form

*Two values moving towards each other: the gap closes twice as fast.*

- 2769 Find the Maximum Achievable Number.
- 2833 Furthest Point From Origin.

## Edge cases

- `t = 1`.

## Related problems

- 2833.
