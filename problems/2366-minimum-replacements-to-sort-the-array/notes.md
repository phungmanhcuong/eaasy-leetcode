## The task

One operation replaces a number by two positive numbers that add up to it. Return the fewest operations to make the array
non-decreasing.

## Background

**The last number never needs to change** (splitting it would only make things smaller). So work from right to left,
keeping a limit: everything must end at or below the next value on the right.

**Splitting a number that is too big.** A number `x` above the limit must become at least `⌈x / limit⌉` parts, which costs
`parts − 1` operations. Among all such splits, the most even one keeps the smallest part as big as possible
(`x / parts`, rounded down). That smallest part becomes the new limit, and a bigger limit only makes life easier for the
numbers further left.

## Approaches

### 1. Go from right to left keeping the limit (the value to the right); a bigger number must be split into ceil(x / limit) parts, and splitting it as evenly as possible keeps the smallest part, x / parts, as large as it can be for the next limit

**Complexity.** O(n).

<!-- code: split_evenly_from_right -->

## The general form

*Make a sequence sorted by only shrinking: go from the end, keep the bound as loose as possible.*

- 2366 Minimum Replacements to Sort the Array.
- 1675 Minimize Deviation in Array.

## Edge cases

- Already sorted (0).
- A split that cannot be even (7 into 3 + 2 + 2).

## Related problems

- 1675.
