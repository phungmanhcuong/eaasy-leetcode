## The task

Same as [problem 3265](../3265-count-almost-equal-pairs-i/README.md), but now up to **two** swaps (in one of the two numbers) are allowed.

## Background

**More variants, same idea.** With 7 digits there are at most 21 single swaps and 21 × 21 double swaps, so a few hundred variants per number.
Pad to the same width, list the variants in a set, and count the earlier numbers found there.

Two swaps in one number can always stand in for one swap in each number, so checking variants of one side is enough.

## Approaches

### 1. Same idea as 3265 with up to two swaps: pad every number to the same width, list everything at most two swaps can make (a few hundred strings), and count the earlier numbers in that list

**Complexity.** O(n · d⁴).

<!-- code: two_swap_variants -->

## The general form

See [problem 3265](../3265-count-almost-equal-pairs-i/README.md): generate every small change and look it up.

- 3267 Count Almost Equal Pairs II.
- 3265 Count Almost Equal Pairs I.

## Edge cases

- Many equal numbers.

## Related problems

- 3265.
