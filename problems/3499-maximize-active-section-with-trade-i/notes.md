## The task

A binary string gets an imaginary `1` at each end. One *trade* turns a block of `1`s that has `0`s on both sides into `0`s, and then turns a block
of `0`s that has `1`s on both sides into `1`s. Do at most one trade. Return the most `1`s the original string can have.

## Background

**What a good trade does.** Removing a block of `1`s between two blocks of `0`s joins the two `0` blocks into one. Turning that big block into
`1`s gains back the removed `1`s plus both `0` blocks. So the net gain is the sizes of the two `0` blocks.

**So:** count the `1`s and add the largest sum of two neighbouring `0` blocks. With fewer than two `0` blocks, no trade helps.

## Approaches

### 1. Removing a block of 1s that sits between two blocks of 0s joins them, and the joined block then turns into 1s; so the gain is the size of two neighbouring 0 blocks; answer = number of 1s + the best such pair

**Complexity.** O(n).

<!-- code: neighbour_zero_blocks -->

## The general form

*Block operations on binary strings: list the blocks and look at neighbouring ones.*

- 3499 Maximize Active Section with Trade I.
- 3501 Maximize Active Section with Trade II.

## Edge cases

- No `0` at all.
- Only one `0` block.

## Related problems

- 3501.
