## The task

Several frogs croak at the same time, each saying `c r o a k` in order; the sounds are mixed together into one
string. Return the fewest frogs that could have made it, or −1 if the string cannot come from complete croaks.

## Background

**Track how many frogs are at each stage.** When you read `r`, some frog that last said `c` must now say `r`;
if there is none, the string is invalid. The same for `o`, `a`, `k`.

**Frogs can be reused.** A frog that finished (`k`) can start again with a new `c`. So the number of frogs
needed is the largest number croaking **at the same time**: count `c` as +1 and `k` as −1 and track the
maximum.

At the end, no frog may be in the middle of a croak.

**Related "most at the same time" problems:** 253 (meeting rooms II), 1094 (car pooling).

## Approaches

### 1. Count frogs at each stage of 'croak'; each letter moves one frog from the previous stage; the answer is the most frogs croaking at once

**Complexity.** O(n) time, O(1) space.

<!-- code: count_stages -->

## The general form

*Interleaved sequences: count items at each stage; the peak of "in progress" is the number of workers.*

- 1419 Minimum Number of Frogs Croaking.
- 253 Meeting Rooms II.
- 1094 Car Pooling.

## Edge cases

- An unfinished croak (−1).
- A letter with no frog ready for it (−1).
- Frogs reused one after another (1).

## Related problems

- 253, 1094.
