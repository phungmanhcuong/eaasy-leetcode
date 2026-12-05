## The task

Return the largest perimeter of a triangle with non-zero area whose three side lengths are taken from the
array, or 0 if no triangle can be formed.

## Background

**Triangle inequality.** Lengths `a ≤ b ≤ c` form a non-degenerate triangle iff `a + b > c` (the other two
inequalities hold automatically).

**Greedy on the sorted array.** Fix the longest side `c = s[i]`. The best chance to satisfy `a + b > c`, and
at the same time the largest perimeter with this `c`, is to take the **two largest** remaining values
`s[i−1]` and `s[i−2]`. If even they fail, **no** pair works for this `c`: move to the next smaller `c`.

Scanning `c` from the largest downwards, the first success is the overall maximum: any triangle with a
smaller longest side has perimeter `< 3c' ≤ …` at most `s[i'] + s[i'−1] + s[i'−2]` for a later `i'`, which is
not larger.

So only **consecutive triples** in sorted order need to be checked: O(n log n).

**Why not all triples.** O(n³) is unnecessary; the sorted order makes two of the three choices automatic.

**Related uses of the sorted triangle inequality.** 611 (count valid triangles: two pointers for each longest
side), 2971 (largest perimeter polygon: prefix sums), 812.

## Approaches

### 1. Sort; from the largest side downwards, the first triple of consecutive elements that forms a triangle is the best

**Complexity.** O(n log n) time.

<!-- code: sort_and_scan -->

## The general form

*Polygon inequality on sorted lengths: the longest side must be shorter than the sum of the others.*

- 976 Largest Perimeter Triangle (three consecutive elements).
- 611 Valid Triangle Number (count: two pointers).
- 2971 Find Polygon With the Largest Perimeter (prefix sums).
- 1053-style greedy on sorted data.

## Edge cases

- `a + b = c` (degenerate: not a triangle).
- No triangle at all (0).
- The largest elements unusable, a triangle further down.
- Equal sides.

## Related problems

- 611 Valid Triangle Number, 2971, 812 Largest Triangle Area.
