## The task

A binary array. One move swaps two neighbouring values. Return the fewest moves so that the array has `k` ones
in a row somewhere.

## Background

**Which ones to use?** It is always best to gather `k` ones that are already **next to each other in the list
of ones** (positions `p[i] … p[i+k−1]`). Try every such window.

**A trick to handle "side by side".** We want the chosen ones at positions `t, t+1, …, t+k−1`. Subtract each
one's index in the list: `q[i] = p[i] − i`. Then "ending side by side" becomes "ending all at the **same**
value", and the number of moves is `sum of |q[i] − target|`.

**The best target is the median.** Moving everyone to the middle value minimises the sum of distances. With
prefix sums of `q`, each window's cost is O(1):

```text
cost = (median · (left count) − sum of left part) + (sum of right part − median · (right count))
```

**Related:** 462 (minimum moves to equal array elements: the median fact), 296, 2448.

## Approaches

### 1. Take the positions of the ones and subtract their index (so 'side by side' becomes 'equal'); for every k consecutive ones, the cheapest gathering point is their median; prefix sums give each window's cost in O(1)

**Complexity.** O(n) time and space.

<!-- code: median_window -->

## The general form

*Gather items with the fewest moves: the median is the best meeting point; prefix sums price every window.*

- 1703 Minimum Adjacent Swaps for K Consecutive Ones.
- 462 Minimum Moves to Equal Array Elements II.
- 2448 Minimum Cost to Make Array Equal.

## Edge cases

- `k = 1` (0).
- The ones already together (0).

## Related problems

- 462, 2448.
