## The task

Split an array of non-negative integers into `k` non-empty **contiguous** parts so that the **largest part sum
is as small as possible**. Return that sum.

## Background

"Minimise the maximum" is the signature of **binary search on the answer**.

**Turn the optimisation into a yes/no question.** Fix a limit `L` and ask: *can the array be split into at most
`k` parts, each with sum ≤ `L`?* This is easy to answer greedily: walk through the array and keep adding to the
current part; when the next number would exceed `L`, start a new part. Filling each part as far as possible
uses the **fewest parts** for this limit (cutting earlier never helps), so the answer is "yes" exactly when
that count is ≤ `k`.

**The question is monotone in `L`.** A larger limit never needs more parts. So there is a threshold: all limits
below it fail, all from it on succeed. The threshold is the answer, found by binary search over

```text
lo = max(nums)     (a part must hold its largest element)
hi = sum(nums)     (one part)
```

*"At most k" versus "exactly k":* if fewer than `k` parts suffice, further cuts can be added without raising
the maximum (n ≥ k), so the two are equivalent.

Each test is one pass: O(n log(sum)) in total.

**The DP alternative.** `best[j][i]` = the answer for the first `i` numbers and `j` parts; the last part is
`nums[cut … i−1]`:

```text
best[j][i] = min over cut of  max( best[j−1][cut], sum(cut … i−1) )
```

O(k·n²). It is what one derives first, it does not need the monotonicity insight, and it generalises to costs
that are not monotone; but the binary search is simpler and far faster here.

**Recognising the pattern.** *Minimise the largest / maximise the smallest of something, where checking a
candidate value is easy and monotone:* search the value. The feasibility check is usually a greedy scan.

## Approaches

### 1. Binary search on the largest allowed sum, with a greedy count of parts

**Complexity.** O(n log(sum of the array)) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_answer -->

### 2. DP: best[j][i] = smallest largest-sum for the first i numbers in j parts

**Complexity.** O(k·n²) time, O(k·n) space (O(n) with a rolling row).

**Choose it when** deriving a first solution, or when the cost of a part is not a plain sum.

<!-- code: dp_partitions -->

## The general form

*Binary search on the answer with a greedy feasibility test:*

| Problem | Search for | Feasibility test |
|---|---|---|
| 410 Split Array Largest Sum | smallest largest part sum | greedy count of parts |
| 1011 Capacity To Ship Packages Within D Days | smallest capacity | the same scan (days) |
| 875 Koko Eating Bananas | smallest speed | total hours by division |
| 1482 Minimum Number of Days to Make m Bouquets | smallest day | count bouquets in one pass |
| 1552 Magnetic Force Between Two Balls | largest minimum distance | greedy placement |
| 2064 Minimized Maximum of Products Distributed | smallest maximum | stores needed by division |
| 774 Minimize Max Distance to Gas Station | real-valued answer | stations needed |

## Edge cases

- `k = 1` (the total) and `k = n` (the largest element).
- One element much larger than the rest (it fixes the answer).
- Zeros.
- Sums near the 32-bit limit (the midpoint must not overflow).

## Related problems

- 1011 Capacity To Ship Packages Within D Days, 875 Koko Eating Bananas, 1552, 1231 Divide Chocolate.
