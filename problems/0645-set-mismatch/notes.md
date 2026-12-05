## The task

The array should contain every number from 1 to `n` once, but one number was **replaced by a copy of another**:
one value appears twice and one is missing. Return `[duplicate, missing]`.

## Background

A combination of problems 442 (find the duplicate) and 448 (find the missing number), solvable with a hash set
in O(n) memory. Three constant-memory techniques are worth knowing; they all exploit that the values are
`1 … n`.

**1. The array as its own hash table (sign marking).** Value `v` marks cell `v − 1` by negating it. Arriving at
a cell that is already negative reveals the **duplicate**; after the pass, the one cell that stayed positive
belongs to the **missing** value.

**2. Two unknowns, two equations.** Let `d` be the duplicate and `m` the missing number. Comparing the array
with `1 … n`:

```text
Σ nums   − Σ i   = d − m
Σ nums²  − Σ i²  = d² − m² = (d − m)(d + m)
```

Dividing gives `d + m`; then `d` and `m` follow. No modification of the input, no extra memory; the sums of
squares need 64-bit arithmetic. (Accumulating the differences term by term keeps the intermediate values
small.)

**3. XOR.** XOR-ing all array values with `1 … n` leaves `d ^ m`. Any set bit of that value distinguishes `d`
from `m`: split all numbers (array values and `1 … n`) by that bit and XOR each group separately, as in problem
260; a final pass decides which of the two results is the duplicate.

**Sorting** works too (the duplicate is an equal neighbour, the missing number a gap) at O(n log n), with care
for a missing 1 or a missing `n`.

## Approaches

### 1. Negate the cell each value points to: a second visit reveals the duplicate, an unmarked cell the missing number

**Complexity.** O(n) time, O(1) extra space if the input may be modified (a copy is made here).

**Choose it when** asked this question.

<!-- code: sign_marking -->

### 2. Two equations from the sum and the sum of squares

**Complexity.** O(n) time, O(1) space, read-only.

**Choose it when** the input must stay untouched.

<!-- code: sum_and_squares -->

## The general form

See the table in [problem 442](../0442-find-all-duplicates-in-an-array/README.md): values confined to the index
range (41, 268, 287, 442, 448, 645).

| Unknowns | Equations / tools |
|---|---|
| one missing (268) | sum, or XOR |
| one duplicate, one missing (645) | sum and sum of squares; or XOR and a splitting bit; or marking |
| two missing (LeetCode 17.19-style) | sum and sum of squares; or XOR split |
| many (442, 448) | marking or cyclic sort |

## Edge cases

- The missing number is 1 or `n`.
- The duplicate is smaller or larger than the missing number (the sign of `d − m`).
- Unsorted input.

## Related problems

- 442 Find All Duplicates in an Array, 448 Find All Numbers Disappeared in an Array, 268 Missing Number, 260
  Single Number III.
