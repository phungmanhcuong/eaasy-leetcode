## The task

The digit string `num` was made by writing a list of positive integers with no leading zeros, in non-decreasing
order, without separators. Count the possible lists, modulo 10⁹ + 7.

## Background

**DP on the last number.** Let `ways(i, l)` = the number of valid lists for the first `i` digits whose last number
is the last `l` digits. That number must not start with `0`. The number before it ends at position `j = i − l`:

- if it is **shorter**, it is automatically smaller: any length below `l` is fine;
- if it has the **same length**, it must not be bigger: compare the two `l`-digit pieces;
- a longer previous number would be bigger: not allowed.

**Two speed-ups make it O(n²).**

- **Prefix sums over the length** give "all shorter lengths" in O(1).
- **Comparing two equal-length pieces in O(1)**: a table `lcp[a][b]` of how many digits the suffixes starting at
  `a` and `b` have in common. The first difference (if any) decides.

## Approaches

### 1. ways[i][len] = splits of the first i digits whose last number has length len; a shorter previous number always fits, an equal-length one must not be bigger (compare fast with a longest-common-prefix table); prefix sums over len keep it O(n^2)

**Complexity.** O(n²) time and space.

<!-- code: dp_with_lcp -->

## The general form

*Split a string into increasing numbers: DP over the last piece, prefix sums over lengths, LCP for fast
comparisons.*

- 1977 Number of Ways to Separate Numbers.
- 1416 Restore The Array.
- 91 Decode Ways.

## Edge cases

- A leading zero (0 ways).
- All digits equal (every split with non-decreasing lengths works).

## Related problems

- 1416, 91.
