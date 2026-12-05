## The task

Balloons in a row carry numbers. Bursting balloon `i` earns `nums[left] · nums[i] · nums[right]` coins, where
`left` and `right` are its current neighbours (a missing neighbour counts as 1); the balloon then disappears and
its neighbours become adjacent. Burst all balloons in the order that earns the most coins.

## Background

**Why the natural recursion does not work.** "Which balloon do I burst **first**?" splits the row into a left
and a right part, but the parts are **not independent**: after the first balloon is gone, balloons from the two
sides become neighbours of each other, so what one side earns depends on what happens on the other. The state
would have to describe the whole set of remaining balloons: 2ⁿ states.

**Think about the last step instead.** "Which balloon is burst **last**?" Suppose balloon `k` is the last one of
some stretch to go. Then **until that moment `k` stands like a wall**: everything to its left is burst without
ever seeing anything to its right, and vice versa. The two sides are independent sub-problems, each bounded by
`k` on one side. And when `k` finally bursts, its neighbours are known: the two balloons bounding the stretch.

**The state: an open interval.** Add a virtual balloon of value 1 at each end. Let

```text
best[l][r] = most coins from bursting all balloons strictly between l and r, with l and r still standing
best[l][r] = max over k in (l, r) of   best[l][k] + a[l]·a[k]·a[r] + best[k][r]
```

The boundaries `l` and `r` are exactly the neighbours `k` sees when it goes last. The answer is `best[0][n+1]`.
Intervals are filled in order of increasing length (the standard order for interval DP, problems 87 and 241).

**The lesson.** When removing an element makes the remaining pieces interact, **reverse time**: decide the *last*
operation, or equivalently build the sequence backwards (adding balloons instead of removing them). The same
reversal solves 1039 (triangulation), 1000 (merge stones), 546 (remove boxes), and matrix-chain multiplication,
where "the last multiplication" is the split point.

## Approaches

### 1. Interval DP: choose the balloon that is burst LAST in each open interval

**Complexity.** O(n²) intervals, O(n) choices each: O(n³) time (n ≤ 300: 4.5 million triples), O(n²) space.

**Choose it when** asked this question.

<!-- code: interval_dp -->

### 2. The same recurrence, top-down with memo

**Complexity.** O(n³) time, O(n²) space plus the recursion.

**Choose it when** deriving the recurrence; the bottom-up loop is considerably faster in Python.

<!-- code: memo_recursion -->

## The general form

See the tables in problems 87 and 241: *solve a range by trying every split point.* What the split point means
is the modelling decision:

| Problem | The split point is |
|---|---|
| 312 Burst Balloons | the balloon burst last |
| 1039 Minimum Score Triangulation of Polygon | the third corner of the triangle on the base edge |
| 1547 Minimum Cost to Cut a Stick | the cut made first (cuts do not interact across it) |
| 1000 Minimum Cost to Merge Stones | where the final merge joins |
| 375 Guess Number Higher or Lower II | the first guess (worst case over both sides) |
| matrix-chain multiplication | the last multiplication |

## Edge cases

- A single balloon (its value, with both virtual neighbours 1).
- Zeros (bursting a 0 earns nothing; when it goes matters for its neighbours).
- Equal values.

## Related problems

- 1039 Minimum Score Triangulation of Polygon, 1547 Minimum Cost to Cut a Stick, 1000 Minimum Cost to Merge
  Stones, 241 Different Ways to Add Parentheses.
