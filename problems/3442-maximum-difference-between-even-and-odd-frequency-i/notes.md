## The task

Pick a letter `a` that appears an odd number of times and a letter `b` that appears an even number of times. Return the largest possible
`count(a) − count(b)`.

## Background

**Make one count big and the other small.** Take the largest odd count and the smallest even count.

## Approaches

### 1. Count the letters; the biggest difference is the largest odd count minus the smallest even count

**Complexity.** O(n).

<!-- code: max_odd_min_even -->

## The general form

*Maximise a difference: maximise one side and minimise the other on their own.*

- 3442 Maximum Difference Between Even and Odd Frequency I.
- 3445 Maximum Difference Between Even and Odd Frequency II.

## Edge cases

- Only one odd and one even letter.

## Related problems

- 3445.
