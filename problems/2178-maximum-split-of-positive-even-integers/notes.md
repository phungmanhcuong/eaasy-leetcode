## The task

Split `finalSum` into as many **different** positive even numbers as possible. Return any such split, or an empty list
if there is none.

## Background

**Odd sums are impossible:** even numbers always add up to an even number.

**Use the smallest numbers first.** To get as many numbers as possible, take 2, 4, 6, … while what is left is at least
the next even number. When what is left is smaller than that, add it to the last (largest) number. It stays even, and
it stays different from the others because it only gets bigger.

**Checking.** Any split with the same (largest) count is accepted.

## Approaches

### 1. Odd sums are impossible; take 2, 4, 6, ... while the rest is still bigger than the next even number; add whatever is left to the last number

**Complexity.** O(√finalSum).

<!-- code: smallest_evens -->

## The general form

*"As many different numbers as possible with a fixed sum": take the smallest ones, then put the rest on the last.*

- 2178 Maximum Split of Positive Even Integers.
- 1414 Find the Minimum Number of Fibonacci Numbers Whose Sum Is K.

## Edge cases

- Odd sums (empty).
- `finalSum = 2`.

## Related problems

- 1414.
