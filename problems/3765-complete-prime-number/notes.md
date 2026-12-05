## The task

A number is *complete prime* if every prefix and every suffix of its digits, read as a number, is prime. Is `num` complete prime?

## Background

**Just check them all.** There are at most 2 · 10 pieces, and trial division up to the square root is fast enough.

## Approaches

### 1. Check every prefix and every suffix of the digits, as numbers, for being prime (trial division)

**Complexity.** O(digits · √num).

<!-- code: prefixes_and_suffixes -->

## The general form

*Properties of all prefixes and suffixes: build each one and test it.*

- 3765 Complete Prime Number.
- 2614 Prime In Diagonal.

## Edge cases

- One digit.

## Related problems

- 2614.
