## The task

The string has only `a` and `b`. You may remove any substring with as many `a`s as `b`s, as often as you like. Return the shortest possible length.

## Background

**The difference never changes.** Each removal takes equal numbers of `a` and `b`. So at least `|count(a) − count(b)|` letters stay.

**That is reachable.** While both letters remain, somewhere an `a` sits next to a `b`; removing that pair is allowed. Keep going until only one kind
is left.

## Approaches

### 1. Every removal takes as many a's as b's, so the difference stays the same; and while both letters remain, some neighbouring 'ab' or 'ba' can be removed; so the answer is |count(a) - count(b)|

**Complexity.** O(n).

<!-- code: difference_of_counts -->

## The general form

*Find what an operation never changes; often that alone gives the answer.*

- 3746 Minimum String Length After Balanced Removals.
- 1653 Minimum Deletions to Make String Balanced.

## Edge cases

- Only one letter in the string.

## Related problems

- 2116.
