## The task

In one operation, remove two numbers that add up to `k`. Return the most operations you can do.

## Background

**Pair greedily.** Walk through the numbers. If a partner `k − x` is waiting (seen but not paired), pair them;
otherwise `x` waits. Each value can only pair with one other value, so pairing as soon as possible never
loses anything.

This is [problem 1](../0001-two-sum/README.md) (two sum), repeated with counts.

## Approaches

### 1. Walk the numbers; if a waiting partner k - x exists, pair them; otherwise wait

**Complexity.** O(n) time and space.

<!-- code: count_partners -->

## The general form

*Count disjoint pairs with a fixed sum: two-sum with a count of waiting values.*

- 1679 Max Number of K-Sum Pairs.
- 1 Two Sum.
- 1010 Pairs of Songs With Total Durations Divisible by 60.

## Edge cases

- `x = k − x` (a number pairs with an equal one).
- No pairs (0).

## Related problems

- 1, 1010.
