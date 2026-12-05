## The task

For every index of an array, return the product of all the other elements. The solution must run in O(n) and
must **not use division**. The follow-up asks for O(1) extra memory (the output array does not count).

## Background

**"Everything except position i" = "everything before i" × "everything after i".** Excluding one element splits
the array into a prefix and a suffix, and both can be accumulated with running products:

```text
nums:     1    2    3    4
left:     1    1    2    6        product of what is to the left of each index
right:   24   12    4    1        product of what is to the right
answer:  24   12    8    6        left × right
```

This prefix/suffix decomposition is the pattern of problem 42 (water = min of two maxima) and 135 (candy = max
of two passes): *combine a left-to-right summary with a right-to-left summary at each position*.

**Why not divide the total product by each element?** Zeros. With one zero the total is 0 and the division
`0 / 0` at that index is undefined; with two zeros everything is 0. Division can be made to work by counting
zeros and handling three cases, and it does not generalise: the prefix/suffix method works for any
**associative operation without an inverse** (minimum, maximum, gcd, bitwise AND/OR, matrix product). "All
except one" with a non-invertible operation is exactly when prefix and suffix arrays are needed.

**Saving the second array.** Store the left products in the output array. On the way back, the right product is
needed only one index at a time: keep it in a single variable that grows as the scan moves left. The output
array ends up holding `left × right`.

## Approaches

### 1. Prefix products in the output, then a suffix product on the way back

**Complexity.** Two passes: O(n) time; O(1) extra space besides the output.

**Choose it when** asked this question.

<!-- code: prefix_suffix -->

### 2. Separate prefix and suffix arrays

**Complexity.** O(n) time, O(n) extra space.

**Choose it when** explaining the idea; the two arrays are the picture above.

<!-- code: two_arrays -->

## The general form

*For each position, combine an aggregate of everything on its left with one of everything on its right:*

| Problem | Aggregate |
|---|---|
| 238 Product of Array Except Self | product |
| 42 Trapping Rain Water | maximum on each side |
| 135 Candy | chain lengths from each side |
| 2420 Find All Good Indices, 2100 Find Good Days to Rob the Bank | lengths of monotone runs on each side |
| 1525 Number of Good Ways to Split a String | distinct letters on each side |
| 724 Find Pivot Index | sums (here subtraction works too, because sums have an inverse) |
| 2906 Construct Product Matrix | product modulo m, where division is not available either |

## Edge cases

- One zero (only that index gets a non-zero product).
- Two or more zeros (all results are 0).
- Negative numbers.
- Two elements (each result is the other element).

## Related problems

- 42 Trapping Rain Water, 152 Maximum Product Subarray, 724 Find Pivot Index, 2906 Construct Product Matrix.
