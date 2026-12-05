## The task

Decide whether an array of even length can be reordered so that `arr[2i + 1] = 2 · arr[2i]` for every `i`:
that is, whether it can be split into pairs `(x, 2x)`.

## Background

**Who is forced?** Consider the remaining value `x` with the **smallest absolute value**. It cannot be the
double of anything remaining (its half would have a smaller magnitude and would have been handled already),
so it must be the *half* of its pair: it needs a partner `2x`. That makes the matching forced:

```text
for x in distinct values by increasing |x|:
    need = count[x]                      (copies not yet consumed as doubles)
    if count[2x] < need: impossible
    count[2x] −= need
```

**Sorting by absolute value handles negatives.** For negative numbers "double" is *more negative*: `−2`
pairs with `−4`. Ordering by `|x|` treats both signs uniformly (alternatively sort ascending and pair
negatives with `x / 2`).

**Zero** pairs only with zero: its count must be even.

**Why greedy is safe.** Every step is forced, so if the procedure fails no pairing exists; if it finishes,
it has produced one.

**Same pattern: forced matching from an extreme.** 2007 (find the original array from a doubled array: the
same procedure, returning the halves), 846 / 1296 (hands of straights: the smallest card must start a group),
659, 1296.

## Approaches

### 1. Process the values in order of absolute value; every remaining x must be paired with a 2x

**Complexity.** O(n log n) time (sorting the distinct values), O(n) space.

<!-- code: pair_by_absolute_value -->

## The general form

See [problem 846](../0846-hand-of-straights/README.md): the extreme element has only one possible role.

- 954 Array of Doubled Pairs (yes / no).
- 2007 Find Original Array From Doubled Array (return the halves).
- 846 Hand of Straights, 1296 Divide Array in Sets of K Consecutive Numbers.
- 659 Split Array into Consecutive Subsequences.
- 2122 Recover the Original Array.

## Edge cases

- Zeros (even count required).
- Negative numbers (the partner is twice as negative).
- Chains `1, 2, 4, 8` (pair `1–2` and `4–8`, not `2–4`).
- Counts that do not balance.

## Related problems

- 2007, 846 Hand of Straights, 1296.
