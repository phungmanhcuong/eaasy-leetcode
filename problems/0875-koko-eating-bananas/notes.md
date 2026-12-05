## The task

Koko eats bananas at a fixed speed of `k` per hour; each hour she eats from **one** pile (finishing early does
not let her start another). Given the piles and `h ≥ len(piles)` hours, return the smallest integer `k` that
lets her finish in time.

## Background

**The canonical "binary search on the answer".** Three ingredients:

1. **A feasibility test.** For a given speed the time needed is

```text
hours(k) = Σ ⌈pile / k⌉
```

   computed in O(n).

2. **Monotonicity.** A higher speed never needs more hours: if `k` works, so does every larger speed. The
   feasible speeds form a suffix of the candidate range, and the answer is its first element.

3. **A search range.** The lowest speed is 1; at `k = max(pile)` every pile takes one hour, which is enough
   because `h ≥ number of piles`. Search `[1, max(pile)]` for the first feasible `k`: O(n log M).

```text
lo = 1, hi = max(piles)
while lo < hi:
    mid = (lo + hi) / 2
    hours(mid) <= h  →  hi = mid          feasible: the answer is mid or smaller
    else             →  lo = mid + 1
```

**Ceiling division in integers.** `⌈p / k⌉ = (p + k − 1) / k`. No floating point (which would misround large
values).

**Overflow.** The total number of hours can exceed 32 bits (10⁴ piles of 10⁹ at speed 1): use a 64-bit sum.

**Recognising the pattern.** *"Find the minimum X such that some condition holds", where the condition is
easy to test for a given X and stays true as X grows.* The same skeleton solves 1011 (ship capacity), 410
(split array largest sum), 1283 (smallest divisor), 1482 (bouquets), 2187 (trips), 1552 (maximise a minimum:
the mirrored version).

## Approaches

### 1. Binary search the smallest speed for which the total hours fit

**Complexity.** O(n log M) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_speed -->

### 2. Try speeds 1, 2, 3, ... until one works

**Complexity.** O(n · M) time (marked slow); the search made explicit.

<!-- code: try_speeds_upwards -->

## The general form

See the predicate table in [problem 704](../0704-binary-search/README.md).

| Problem | Search over | Feasibility test |
|---|---|---|
| 875 Koko Eating Bananas | eating speed | Σ ⌈pile / k⌉ ≤ h |
| 1011 Capacity To Ship Packages Within D Days | capacity | greedy filling uses ≤ D days |
| 410 Split Array Largest Sum | largest part sum | greedy split uses ≤ k parts |
| 1283 Find the Smallest Divisor Given a Threshold | divisor | Σ ⌈x / d⌉ ≤ threshold |
| 1482 Minimum Number of Days to Make m Bouquets | day | enough runs of k bloomed flowers |
| 1552 Magnetic Force Between Two Balls | minimum distance (maximise) | greedy placement fits m balls |

## Edge cases

- `h` equal to the number of piles (speed = the largest pile).
- Very many hours (speed 1).
- A single huge pile.
- Sums of hours beyond 32 bits.

## Related problems

- 1011, 410 Split Array Largest Sum, 1283, 1482, 2187 Minimum Time to Complete Trips.
