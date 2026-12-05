## The task

Repeatedly pick a number `x` from the array, earn `x` points, and delete **every** element equal to `x − 1` or
`x + 1`. Return the maximum number of points.

## Background

**Step 1: positions do not matter, values do.** Once one copy of `x` is taken, all copies of `x − 1` and
`x + 1` are gone, and nothing prevents taking the other copies of `x`. So the decision is per **value**: take
all copies of `v` (earning `v · count(v)`) or none.

**Step 2: this is House Robber.** Line the values up on the number line `0, 1, 2, …, max` with
`points[v] = v · count(v)`. Taking value `v` forbids `v − 1` and `v + 1`: *no two adjacent positions may both
be taken*: exactly [problem 198](../0198-house-robber/README.md):

```text
best[v] = max(best[v − 1],  best[v − 2] + points[v])
```

with two rolling variables.

**The transformation is the lesson.** The problem statement describes a process (pick, delete, repeat); the
solution comes from recognising the static structure behind it (choose a set of values with no two
consecutive). Bucketing by value is the bridge.

**When the value range is large.** The bucket array costs O(max). If values were up to 10⁹, sort the distinct
values instead and apply the same recurrence along the sorted list, with one difference: two neighbours in the
list conflict only if they differ by **exactly 1**; otherwise the gain is simply added.

## Approaches

### 1. Total the points per value, then House Robber over the values 0..max

**Complexity.** O(n + max) time, O(max) space.

**Choose it when** asked this question (values ≤ 10⁴).

<!-- code: bucket_house_robber -->

### 2. House Robber over the sorted distinct values; only values that differ by exactly 1 conflict

**Complexity.** O(n log n) time, O(n) space, independent of the value range.

**Choose it when** values can be huge.

<!-- code: sorted_distinct_values -->

## The general form

See the take-or-skip table in [problem 198](../0198-house-robber/README.md).

*Reduce to "choose items on a line, no two adjacent":*

- 198 House Robber (the base form), 213 (circular), 337 (tree).
- 740 Delete and Earn (bucket by value first).
- 2140 Solving Questions With Brainpower (skip a variable number).
- 1388 Pizza With 3n Slices (circular, with a count).
- 3186 Maximum Total Damage With Spell Casting (conflict distance 2: the sorted-values variant).

## Edge cases

- All elements equal (take everything).
- Values with gaps between them (no conflict across a gap).
- Many copies of a small value next to one copy of a larger value.
- A single element.

## Related problems

- 198 House Robber, 213 House Robber II, 2140 Solving Questions With Brainpower.
