## The task

You can change `arr` in two ways: cut it into pieces and put them in any order (costs `k`, any number of times), and add or subtract any
amount from an element (costs that amount). Return the least cost to make `arr` equal to `brr`.

## Background

**Reorder zero times or once.** One cut into single elements already allows any order, so more reorders never help.

- No reorder: pay `|arr[i] − brr[i]|` at each position.
- One reorder: pay `k`, then pick the best order. Matching the sorted `arr` with the sorted `brr` gives the smallest total (crossing pairs never
  help).

Return the smaller one.

## Approaches

### 1. Without reordering, each position costs |arr[i] - brr[i]|; with one reorder (cost k) we can put arr in any order, and matching sorted arr with sorted brr is cheapest; return the smaller of the two

**Complexity.** O(n log n).

<!-- code: with_or_without_reorder -->

## The general form

*Match two lists to minimise the sum of distances: sort both and pair them in order.*

- 3424 Minimum Cost to Make Arrays Identical.
- 2033 Minimum Operations to Make a Uni-Value Grid.

## Edge cases

- Already equal (0).
- A large `k` (never reorder).

## Related problems

- 2033.
