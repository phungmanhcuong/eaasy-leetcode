## The task

A subarray is *trionic* if it strictly rises, then strictly falls, then strictly rises, each part at least one step long. Return the largest sum of a
trionic subarray (one always exists).

## Background

**Three phases, one pass.** For each position, keep the best sum of a subarray that ends here and is currently:

- in the first rise (at least two numbers),
- in the fall that came after a rise,
- in the final rise that came after a fall.

At each step, a rise either extends the first rise (or starts a fresh one with the two neighbours) or extends / begins the final rise. A fall extends
the fall or begins it right after the first rise. Equal neighbours end everything. The answer is the best "final rise" value seen.

## Approaches

### 1. Walk left to right keeping the best sum of a subarray ending here in each phase: first rise (at least 2 numbers), fall after a rise, and final rise after a fall; each step either extends the same phase or moves to the next; equal neighbours break everything

**Complexity.** O(n).

<!-- code: three_phases -->

## The general form

*Best subarray with a shape made of phases: one DP value per phase, moving forward phase by phase.*

- 3640 Trionic Array II.
- 3637 Trionic Array I.

## Edge cases

- Negative numbers (a long first rise may not pay off).

## Related problems

- 3637, 53.
