## The task

List the orders of 1 to `n` in which neighbours always have different parity (odd next to even), sorted in dictionary order. Return the `k`-th
one, or an empty list if there are fewer than `k`.

## Background

**Build it one position at a time.** Try the unused numbers from small to large. For each, count how many valid orders start this way. If `k` is
bigger than that count, skip them all (subtract the count); otherwise this number is right, and move on.

**Counting the rest.** After the start is fixed, the remaining odd numbers fill every other spot and the even numbers fill the rest, in any order.
So there are `odd! · even!` ways, as long as the counts fit the pattern (equal, or one more of the parity that comes first).

**Huge counts.** `k` is at most 10¹⁵, so counts are capped (Java) or big integers are used (Python).

## Approaches

### 1. Build the answer one position at a time; for each candidate number (smallest first), count the alternating arrangements of the rest, which is (odds left)! * (evens left)! when the counts fit; skip whole groups while k is larger than their count

**Complexity.** O(n²).

<!-- code: count_and_skip -->

## The general form

*The `k`-th arrangement in order: count the arrangements under each choice and skip whole groups.*

- 3470 Permutations IV.
- 60 Permutation Sequence.

## Edge cases

- `k` larger than the number of arrangements (empty list).

## Related problems

- 60.
