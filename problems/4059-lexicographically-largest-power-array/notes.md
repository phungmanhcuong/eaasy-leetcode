## The task

Arrange the numbers in any order. For each bit from 14 down to 0, `power` records how long the run of numbers at the start is that all have that bit.
Return the largest possible `power` list (compared from the first entry).

## Background

**Highest bit first.** To make `power[0]` largest, put every number with bit 14 at the start. Their order among themselves is still free, and so is the
order of the rest. So the order so far is a few *groups*: the groups' order is fixed, but the order inside each group is not.

**One bit at a time.** For the next bit, the run starts at the front and passes every group whose numbers all have the bit. In the first group where
some number lacks it, move the numbers that have it to the front of that group (split the group in two); the run stops there. This makes each entry
as large as possible without changing the earlier ones.

**Why not just sort from large to small?** Once a big number like 16385 (bits 14 and 0) is first, the middle bits all give 0 anyway, and the rest of
the order should serve the low bits. For `[6, 7, 7, 12, 16385]`, putting `7, 7` right after it gives bit 0 a run of 3, while sorting gives 1.

## Approaches

### 1. Decide the order bit by bit from the top: keep groups whose inner order is still free; for each bit, the run passes every leading group whose numbers all have the bit, and in the first group that does not, the numbers with the bit move to the front (the group splits in two)

**Complexity.** O(15n).

<!-- code: split_groups -->

## The general form

*Lexicographically best result decided one position at a time: keep the choices still free as groups and split them as each step fixes more.*

- 4059 Lexicographically Largest Power Array.
- 1061 Lexicographically Smallest Equivalent String.

## Edge cases

- Zeros (they never extend a run).
- A big first number that blocks the middle bits.

## Related problems

- 3897.
