## The task

Count the index triples `i < j < k` with `arr[i] + arr[j] + arr[k] == target`, modulo 10⁹ + 7. Values are
between 0 and 100; the array has up to 3,000 elements.

## Background

**Counting index triples = counting value triples with multiplicities.** The order of indices is irrelevant
for the sum, so the array can be reduced to `count[v]`. Enumerate value triples `x ≤ y ≤ z` with
`x + y + z = target` (choose `x` and `y`, `z` follows) and count the ways to pick the indices:

| Shape | Ways |
|---|---|
| `x = y = z` | C(count[x], 3) |
| `x = y < z` | C(count[x], 2) · count[z] |
| `x < y = z` | count[x] · C(count[y], 2) |
| `x < y < z` | count[x] · count[y] · count[z] |

Requiring `x ≤ y ≤ z` makes each multiset of values appear once. Only 101² pairs `(x, y)`: the cost depends
on the value range, not on `n`.

**The usual mistake** is treating equal values like different ones (`count[x]³` instead of `C(count[x], 3)`):
an index cannot be used twice.

**Alternative: fix the middle element.** For every pair `j < k`, the number of valid `i` is the number of
earlier elements equal to `target − arr[j] − arr[k]`: a table of counts of the prefix before `j`. O(n²),
independent of the value range, and the index order `i < j < k` is enforced directly.

**Relation to 3Sum (15).** There the *distinct value triples* are listed (sort + two pointers + skipping
duplicates); here *all index triples* are counted, so duplicates are multiplied instead of skipped.

## Approaches

### 1. Count each value (0..100); enumerate value triples x <= y <= z and multiply the right binomials

**Complexity.** O(n + V²) for value range `V = 101`.

**Choose it when** the value range is small.

<!-- code: count_by_value -->

### 2. For every pair (j, k) add the number of earlier elements equal to target - arr[j] - arr[k]

**Complexity.** O(n²) time.

**Choose it when** values are unbounded (use a hash map for the counts).

<!-- code: pairs_with_prefix_counts -->

## The general form

*k-sum problems: list, count or optimise.*

| Problem | Output | Duplicates |
|---|---|---|
| 15 3Sum | distinct value triples | skipped |
| 923 3Sum With Multiplicity | number of index triples | multiplied |
| 16 3Sum Closest | best sum | irrelevant |
| 259 3Sum Smaller | number of index triples below target | two pointers count ranges |
| 1 Two Sum, 454 4Sum II | pairs / quadruples via hash counts | multiplied |

## Edge cases

- All values equal (C(n, 3)).
- Two of the three values equal, on either side.
- `target` unreachable (0).
- Large counts (the modulus; 64-bit products).

## Related problems

- 15 3Sum, 259 3Sum Smaller, 454 4Sum II, 1 Two Sum.
