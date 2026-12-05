## The task

Decide whether an array of positive integers can be split into two subsets with equal sums.

## Background

**Reduce to subset sum.** If the total is `S`, both parts must sum to `S / 2`. So: `S` must be even, and the
question becomes *is there a subset with sum exactly `S / 2`?* (the rest is automatically the other half).
Subset sum is NP-hard in general, but here the numbers are small (the total is at most 20 000), which allows a
**pseudo-polynomial** dynamic program over the possible totals.

**The 0/1 knapsack DP.** `reachable[t]` = some subset of the numbers processed so far sums to `t`. Processing a
new number `x`:

```text
reachable[t]  =  reachable[t]  or  reachable[t − x]            (leave x out, or put it in)
```

Start with `reachable[0] = true` (the empty subset).

**Why the inner loop runs downwards.** With one array updated in place, going from high `t` to low `t` ensures
that `reachable[t − x]` still refers to the state **before** `x` was considered, so `x` is used at most once.
Going upwards would let `x` be reused (`t − x` may already include it): that is the *unbounded* knapsack of
problem 322. The direction of this loop is the single line that separates the two.

**Bitset form.** The boolean array is a set of integers; shifting it left by `x` is "add `x` to every reachable
total". So the whole update is `bits |= bits << x`, performed on machine words: a factor 64 faster (and one
line in Python, whose integers are arbitrary-length bitsets).

**Quick exits.** An odd total; any single element larger than half; and the target being reached before all
numbers are processed.

## Approaches

### 1. Subset-sum DP over the reachable totals up to half the sum

**Complexity.** O(n · S/2) time, O(S/2) space.

**Choose it when** asked this question.

<!-- code: subset_sum_dp -->

### 2. The same DP with one big integer as a bitset

**Complexity.** O(n · S / w) with word size `w`.

**Choose it when** you want the compact form; mention that it is the same DP.

<!-- code: bitset -->

## The general form

See the knapsack tables in problems 322 and 377. *Choose a subset (each item at most once) to hit or approach a
total:*

| Problem | Question |
|---|---|
| 416 Partition Equal Subset Sum | is half the total reachable? |
| 494 Target Sum | how many sign assignments: count subsets with sum (S + target) / 2 |
| 1049 Last Stone Weight II | the reachable total closest to half |
| 474 Ones and Zeroes | two capacities at once |
| 698 Partition to K Equal Sum Subsets | k parts: bitmask DP / backtracking (no pseudo-polynomial shortcut) |
| 2035 Partition Array Into Two Arrays to Minimize Sum Difference | meet in the middle |

## Edge cases

- An odd total.
- A single element.
- One element larger than half of the total.
- Even total with no valid subset.

## Related problems

- 494 Target Sum, 1049 Last Stone Weight II, 698 Partition to K Equal Sum Subsets, 322 Coin Change.
