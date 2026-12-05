## The task

Choose as many different numbers from 1 to `n` as possible, none of them banned, with a total of at most `maxSum`. Return
how many.

## Background

**Take the smallest allowed numbers first.** Small numbers leave the most room for more numbers. Stop when the next one no
longer fits; bigger ones would not fit either.

## Approaches

### 1. Take the allowed numbers from 1 upwards while the running sum stays within maxSum; smaller numbers leave room for more of them

**Complexity.** O(n + banned).

<!-- code: take_small -->

## The general form

*As many items as possible under a budget: cheapest first.*

- 2554 Maximum Number of Integers to Choose From a Range I.
- 1833 Maximum Ice Cream Bars.

## Edge cases

- Everything banned (0).

## Related problems

- 1833.
