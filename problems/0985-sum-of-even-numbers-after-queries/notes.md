## The task

For each query `[value, index]`, add `value` to `nums[index]` and report the sum of the **even** values of
the array after the update.

## Background

**Maintain the aggregate incrementally.** Recomputing the sum after each query is O(n · q). An update touches
one element, so only that element's contribution changes:

```text
if old value is even: sum −= old
apply the update
if new value is even: sum += new
```

"Remove the old contribution, add the new one" covers all four parity transitions without case analysis.

**Parity of negative numbers.** Test with `x % 2 == 0`. In Java `−3 % 2 == −1`, so a test `x % 2 == 1` for
"odd" would be wrong; comparing with 0 is safe in every language (or use `(x & 1) == 0`).

**The same principle at larger scale.** When updates affect one position and queries need an aggregate over
*ranges*, the incremental idea becomes a Fenwick or segment tree (307); for a single global aggregate a
running value suffices (here, 1352, 2671-style counters).

## Approaches

### 1. Keep the sum of even values; for each query remove the old value's contribution and add the new value's

**Complexity.** O(n + q) time.

<!-- code: running_even_sum -->

## The general form

*An aggregate under point updates: adjust by the changed element only.*

- 985 Sum of Even Numbers After Queries.
- 307 Range Sum Query - Mutable (range aggregates: Fenwick / segment tree).
- 2080-style frequency queries, 1352 Product of the Last K Numbers.
- 303 Range Sum Query - Immutable.

## Edge cases

- Odd ↔ even transitions in both directions.
- Negative values (even negatives count; mind the remainder's sign).
- Zero (even).

## Related problems

- 307 Range Sum Query - Mutable, 303, 1352.
