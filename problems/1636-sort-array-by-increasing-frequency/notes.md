## The task

Sort the numbers by how often they appear (rarest first). Numbers that appear equally often go in
**decreasing** order.

## Background

**Count, then sort with a two-part key:** `(count, −value)`. The first part puts rarer numbers first; the
second breaks ties by putting larger numbers first.

## Approaches

### 1. Count each value; sort by (count ascending, value descending)

**Complexity.** O(n log n).

<!-- code: count_then_sort -->

## The general form

*Sort by a computed key with a tie-break: sort by a pair.*

- 1636 Sort Array by Increasing Frequency.
- 451 Sort Characters By Frequency.
- 1451 Rearrange Words in a Sentence.

## Edge cases

- Negative numbers.
- All counts equal (plain decreasing order).

## Related problems

- 451, 1451.
