## The task

Return the maximum over all index pairs of

```text
|arr1[i] − arr1[j]| + |arr2[i] − arr2[j]| + |i − j|
```

## Background

**An absolute value is a maximum of two linear expressions:** `|x| = max(x, −x)`. A sum of absolute values
is therefore the maximum over all sign choices:

```text
|a| + |b| + |c| = max over s₁, s₂, s₃ ∈ {+1, −1} of  s₁a + s₂b + s₃c
```

**Substitute and separate the indices.** With `a = arr1[i] − arr1[j]`, etc., each sign choice gives

```text
(s₁·arr1[i] + s₂·arr2[i] + s₃·i) − (s₁·arr1[j] + s₂·arr2[j] + s₃·j) = f(i) − f(j)
```

For a fixed sign pattern, the best pair is simply `max f − min f`: a single pass. Maximising over the
patterns gives the answer.

**Only four patterns are needed.** Flipping all three signs swaps the roles of `i` and `j`, so fixing
`s₃ = +1` loses nothing: 4 patterns instead of 8.

**This is the Manhattan-distance trick.** The expression is the L1 distance between the points
`(arr1[i], arr2[i], i)` in three dimensions. The farthest pair in L1 distance in `d` dimensions is found by
`2^(d−1)` linear scans. In two dimensions this is the rotation `(x, y) → (x + y, x − y)` that turns
Manhattan distance into Chebyshev distance: 1330 (reverse subarray to maximise value), 3102 (minimise
Manhattan distances), 1014 (a one-pattern special case).

## Approaches

### 1. For each of the four sign patterns compute max - min of (s1 * a[i] + s2 * b[i] + i)

**Complexity.** O(n) time (four passes), O(1) space.

<!-- code: four_sign_patterns -->

## The general form

*Maximise a sum of absolute differences over pairs: enumerate sign patterns, then max − min of a linear
form.*

- 1131 Maximum of Absolute Value Expression.
- 3102 Minimize Manhattan Distances.
- 1330 Reverse Subarray To Maximize Array Value.
- 1014 Best Sightseeing Pair (signs known in advance).
- 1266 Minimum Time Visiting All Points (Chebyshev distance).

## Edge cases

- All values equal (the answer is `n − 1`, from the index term).
- Two elements.
- Negative values.
- The best pair in the interior.

## Related problems

- 3102, 1014 Best Sightseeing Pair, 1330.
