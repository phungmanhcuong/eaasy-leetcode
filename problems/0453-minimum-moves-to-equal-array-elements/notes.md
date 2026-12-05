## The task

In one move, **n − 1** elements of an array of `n` integers are incremented by 1. Return the minimum number of
moves needed to make all elements equal.

## Background

**Change the frame of reference.** Only the **differences** between elements matter for "all equal". Adding 1
to every element except one changes the differences in exactly the same way as **subtracting 1 from that one
element** and leaving the rest alone. So the puzzle is equivalent to:

```text
in one move, decrement a single element by 1;  make all elements equal
```

Now the answer is obvious: no element can go below the current minimum without wasting moves (the minimum
itself would then have to come down too), so every element is lowered **to the minimum**:

```text
moves = Σ (nums[i] − min) = sum − n · min
```

**The same result by algebra.** Let `m` be the number of moves and `x` the final common value. Each move adds
`n − 1` to the total: `sum + m(n − 1) = n·x`. The minimum element must be incremented in **every** move (if it
were ever skipped it would fall further behind), so `x = min + m`. Substituting gives `m = sum − n·min`.

**The method.** When an operation acts on "all but one", look at its effect **relative** to the rest: it usually
turns into a simpler operation on the single excluded element. The companion problem 462 allows ±1 on one
element; there the best target is the **median**, not the minimum.

**Overflow.** The sum of 10⁵ values of size 10⁹ exceeds 32 bits; the answer itself is guaranteed to fit.

## Approaches

### 1. Incrementing n-1 elements equals decrementing one: answer = sum - n * min

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: sum_minus_min -->

### 2. Sort and add up each element's distance to the minimum

**Complexity.** O(n log n).

**Choose it when** illustrating the reframed problem; the sort is not needed for the result.

<!-- code: sorted_differences -->

## The general form

*Make all elements equal with the fewest unit moves:*

| Allowed move | Best target | Problem |
|---|---|---|
| +1 on n − 1 elements (≡ −1 on one) | the minimum | 453 |
| ±1 on one element | the median | 462, 296 Best Meeting Point |
| ±x on one element, all must agree mod x | the median of the scaled values | 2033 |
| +1 on one, −1 on another | the mean, if it is an integer | 1551, 979 (on a tree) |

## Edge cases

- Already equal (0).
- A single element.
- Negative values.
- Large sums (64-bit intermediate).

## Related problems

- 462 Minimum Moves to Equal Array Elements II, 2033, 1551, 296 Best Meeting Point.
