## The task

Two numbers are *almost equal* if swapping at most two digits of one of them (leading zeros allowed after the swap) makes them equal. Count
the almost-equal pairs.

## Background

**Pad with leading zeros.** Swapping can move a 0 to the front, so write every number with the same number of digits. Then two numbers are
almost equal if one swap in one of them turns it into the other.

**List the variants.** For each number, list everything one swap can make (at most 21 for 7 digits), plus the number itself. Count how many
earlier numbers are in that list. A set makes sure each variant counts once.

## Approaches

### 1. Write all numbers with the same number of digits (leading zeros); for each number, list everything one digit swap can make, and count how many earlier numbers are in that list

**Complexity.** O(n · d²).

<!-- code: one_swap_variants -->

## The general form

*"Equal after small changes": generate every small change of each item and look the results up.*

- 3265 Count Almost Equal Pairs I.
- 3267 Count Almost Equal Pairs II.

## Edge cases

- Different lengths (padding with zeros handles them).

## Related problems

- 3267.
