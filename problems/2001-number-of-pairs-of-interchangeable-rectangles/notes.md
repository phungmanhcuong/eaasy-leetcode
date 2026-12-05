## The task

Two rectangles are *interchangeable* if their width-to-height ratios are equal. Count the interchangeable pairs.

## Background

**Give equal ratios the same key.** Dividing width and height by their greatest common divisor turns `4/8` and
`3/6` both into `1/2`. This avoids floating-point rounding.

**Count pairs as you go.** Each rectangle pairs with every earlier rectangle that has the same key.

## Approaches

### 1. Reduce each width/height ratio by its gcd so equal ratios get the same key; a group of c equal keys gives c(c - 1)/2 pairs

**Complexity.** O(n log max).

<!-- code: reduced_ratio -->

## The general form

*Count equal pairs: normalise to a key, count keys.*

- 2001 Number of Pairs of Interchangeable Rectangles.
- 1512 Number of Good Pairs.

## Edge cases

- Large counts (64 bits).

## Related problems

- 1512.
