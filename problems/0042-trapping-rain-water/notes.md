## The task

Bars of width 1 and given heights stand side by side. After rain, how much water stays between them?

## Background

**Think per column, not per basin.** The water above bar `i` rises until it would spill over the lower of the two
highest walls on either side:

```text
water[i] = min( highest bar in [0..i], highest bar in [i..n-1] ) - height[i]
```

(Including bar `i` in both maxima makes the difference 0 instead of negative.) The answer is the sum over all
columns. Everything else is about computing those two maxima cheaply. Three standard tools apply, each worth
knowing:

1. **Prefix / suffix arrays:** precompute "best so far from the left" and "from the right".
2. **Two pointers:** notice that only the *smaller* of the two maxima matters, and it is known as soon as the
   other side is known to be at least as high.
3. **Monotonic stack:** add the water in horizontal layers, each time a basin is closed by a higher wall.

## Approaches

### 1. Two pointers with running maxima

Keep `lo`, `hi` and the highest wall seen from each side. If `height[lo] < height[hi]`, process `lo`; otherwise
process `hi`.

**Why this is correct.** Claim: when `height[lo] < height[hi]`, then `leftMax ≤ height[hi]`. (A pointer only
moves while its bar is the smaller one, so the larger of the two running maxima is always the bar under the
*other* pointer.) So on the right of `lo` there is a wall at least as high as `leftMax`, the minimum of the two
side maxima for column `lo` is `leftMax`, and the column's water is `leftMax − height[lo]`. The mirror argument
holds for `hi`.

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question: one pass and no extra arrays.

<!-- code: two_pointers -->

### 2. Highest wall to the left and to the right of each cell

Build the suffix-maximum array, then sweep from the left with a running prefix maximum and apply the formula.

**Complexity.** Time O(n), space O(n).

**Choose it when** you want the formula visible; it is the easiest version to prove and the usual first answer in
an interview before optimising to approach 1.

<!-- code: prefix_suffix_max -->

### 3. Monotonic stack, fill layer by layer

Keep a stack of indices whose heights fall from bottom to top. A new bar higher than the top closes a basin: pop
the top (its floor); the new top is the left wall. The layer of water between the walls, above the floor, has
height `min(left, current) − floor` and width `i − left − 1`.

**Complexity.** Each index is pushed and popped once: time O(n), space O(n).

**Choose it when** the data arrives as a stream from the left, or to practise the monotonic stack, which is the
tool for 84 Largest Rectangle in Histogram and the "next greater element" family.

<!-- code: monotonic_stack -->

## The general form

*For every position, combine "best to the left" with "best to the right":*

- 42 Trapping Rain Water: `min(leftMax, rightMax) − h`.
- 238 Product of Array Except Self: prefix product × suffix product.
- 135 Candy: `max(left pass, right pass)`.
- 121 Best Time to Buy and Sell Stock: running minimum on the left only.
- 407 Trapping Rain Water II (2-D): the border can no longer be walked with two pointers; a min-heap of the
  border cells takes the place of "process the lower side first".

## Edge cases

- Fewer than three bars; rising or falling staircases (no water).
- Several walls of equal maximal height.
- Bars of height 0 at the ends.

## Related problems

- 11 Container With Most Water (a different question: only two walls exist), 84 Largest Rectangle in Histogram,
  238 Product of Array Except Self, 407 Trapping Rain Water II.
