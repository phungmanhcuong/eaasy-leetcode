## The task

Build a string by repeatedly appending either `zero` copies of `'0'` or `one` copies of `'1'`. Count the different strings
with a length between `low` and `high`, modulo 10⁹ + 7.

## Background

**Count by length.** A string of length `L` ends with either a block of zeros or a block of ones. So
`ways[L] = ways[L − zero] + ways[L − one]`, like climbing stairs with two step sizes. Different block orders give different
strings, so nothing is counted twice.

## Approaches

### 1. ways[len] = the number of strings of that length: the last block is either `zero` zeros or `one` ones, so ways[len] = ways[len - zero] + ways[len - one]; add up the lengths from low to high

**Complexity.** O(high).

<!-- code: ways_by_length -->

## The general form

See [problem 70](../0070-climbing-stairs/README.md): count sequences of steps that reach a total.

- 2466 Count Ways To Build Good Strings.
- 70 Climbing Stairs.

## Edge cases

- `zero = one`.

## Related problems

- 70.
