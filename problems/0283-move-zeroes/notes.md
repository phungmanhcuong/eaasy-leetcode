## The task

Move every 0 of an array to the end, in place, keeping the relative order of the non-zero values. The follow-up
asks to minimise the number of operations.

## Background

The **in-place compaction** of problems 26 and 27 with the test "keep `x` if `x ≠ 0`", plus one extra
requirement: what lies behind the kept values is not "don't care" but must be **zeros**.

Two ways to produce the zeros:

**Write, then fill.** Copy the non-zero values forward with a read and a write index; afterwards overwrite the
tail with zeros. Every non-zero is written once and every tail cell once: exactly `n` writes.

**Swap.** Keep the invariant *"all non-zeros so far are at the front, followed by a block of zeros that ends at
the read position"*. When a non-zero value is read, swap it with the first zero of that block; the block of
zeros moves one step to the right. One pass, and nothing else to do at the end. This is a **stable partition**
of the array into "non-zero | zero" that happens to be easy because the second group consists of identical
elements (swapping zeros around cannot disturb their "order").

**The follow-up: fewer operations.** Writes happen only for non-zero elements. With few non-zeros the swap
version does very little; with few zeros the fill version does almost nothing in its second loop. Both avoid the
naive "shift everything left for each zero found", which is O(n²).

Do not confuse with problem 27's swap-with-last trick: that one does not keep the order of the kept elements,
which this problem requires.

## Approaches

### 1. Copy the non-zeros forward, fill the rest with zeros

**Complexity.** O(n) time, O(1) space; `n` writes.

**Choose it when** asked this question.

<!-- code: write_then_fill -->

### 2. Swap each non-zero with the first zero position

**Complexity.** O(n) time, O(1) space; one swap per non-zero element.

**Choose it when** a single pass is wanted, or elements are not plain numbers (the swap keeps every element
object, where "fill with zeros" would have to recreate them).

<!-- code: swap -->

## The general form

See the table in [problem 26](../0026-remove-duplicates-from-sorted-array/README.md): *keep the elements that
pass a test, in place, in order.* Partition-style relatives: 905 Sort Array By Parity (order free: swap from
both ends), 75 Sort Colors (three groups), 2161 Partition Array According to Given Pivot (stable, three groups:
needs extra space or several passes), 86 Partition List (stable on a linked list for free).

## Edge cases

- No zeros; all zeros.
- Zeros already at the end.
- A single element.
- Negative numbers (only 0 moves).

## Related problems

- 27 Remove Element, 26 Remove Duplicates from Sorted Array, 75 Sort Colors, 905 Sort Array By Parity.
