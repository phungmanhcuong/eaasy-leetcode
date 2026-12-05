## The task

Change as few numbers as possible so that **every** window of `k` consecutive numbers has XOR 0.

## Background

**Neighbouring windows force a repeating pattern.** Two windows that start one apart share `k − 1` numbers. If
both XOR to 0, the number that leaves (`nums[i]`) must equal the number that enters (`nums[i + k]`). So the
array must repeat with period `k`: all positions with the same `index mod k` hold the **same value**, and those
`k` values XOR to 0.

**Choose one value per group.** Group `g` holds positions `g, g + k, g + 2k, …`. Picking value `v` for it costs
`(group size) − (how many already equal v)`.

**DP over groups and the XOR so far.** `best[x]` = fewest changes for the groups done so far, with their chosen
values XOR-ing to `x` (values are below 1,024). For the next group, either:

- keep one of the values already in it (try each distinct value), or
- change the whole group to whatever value is needed: then any earlier XOR works, so use the smallest `best`.

That second option is what keeps it fast: we never need to try all 1,024 values for a group.

## Approaches

### 1. All windows of size k have XOR 0 exactly when positions i and i + k always hold equal values; so choose one value per group (index mod k) with total XOR 0; DP over groups and XOR so far

**Complexity.** O(k · 1024 · distinct values per group) ≈ O(1024 · n).

<!-- code: groups_by_mod -->

## The general form

*Every window of size k satisfies a rule: often forces period k; then pick one value per residue class.*

- 1787 Make the XOR of All Segments Equal to Zero.
- 2033 Minimum Operations to Make a Uni-Value Grid.

## Edge cases

- `k = 1` (every number must be 0).
- Already all windows XOR to 0.

## Related problems

- 2033.
