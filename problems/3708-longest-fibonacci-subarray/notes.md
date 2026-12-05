## The task

A subarray is *Fibonacci* if every number from its third on equals the sum of the two before it (subarrays of length 1 or 2 always count). Return the
longest one.

## Background

**One run at a time.** Keep the length of the Fibonacci run ending here. If the current number is the sum of the previous two, the run grows; otherwise
the last two numbers start a new run of length 2.

## Approaches

### 1. Any two neighbours form a valid subarray; walk from the third number on, growing the current run while each number equals the sum of the two before it, otherwise restart at length 2

**Complexity.** O(n).

<!-- code: fib_run -->

## The general form

*Longest stretch where a local rule holds: track the current run.*

- 3708 Longest Fibonacci Subarray.
- 873 Length of Longest Fibonacci Subsequence.

## Edge cases

- Sums that overflow 32-bit numbers.

## Related problems

- 873.
