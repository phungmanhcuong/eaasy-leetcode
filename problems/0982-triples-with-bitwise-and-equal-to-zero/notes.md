## The task

Count the **ordered** index triples `(i, j, k)` (indices may repeat) with `nums[i] & nums[j] & nums[k] == 0`.
Up to 1,000 numbers below 2¹⁶.

## Background

**Split the triple: pairs first.** All triples would be 10⁹ operations. But `a & b & c = (a & b) & c`, and
there are only 2¹⁶ possible values of `a & b`:

1. count, for every value `v`, the ordered pairs with `nums[i] & nums[j] = v` (10⁶ operations);
2. for each `c`, add the counts of all `v` with `v & c = 0`.

**Step 2, simple version.** Loop over the **distinct** pair values (a hash map): at most 2¹⁶ per `c`, usually
far fewer.

**Step 2, with submask enumeration.** `v & c = 0` means `v` is a **submask of the complement** of `c`. The
loop

```text
sub = free
while True:  use sub;  if sub == 0: break;  sub = (sub − 1) & free
```

visits exactly the submasks of `free` in decreasing order: `(sub − 1)` flips the lowest set bit and
everything below it, `& free` keeps only allowed bits. A number with `z` zero bits costs `2^z` steps.

**Meet in the middle.** "Precompute all combinations of half of the choices, then match the other half"
turns `n³` into `n² + n · V`: the idea behind 454 (4Sum II), 1 (two sum) and 2035.

**Further.** The pair counts can be replaced by a *sum over supersets* (zeta transform) so that the whole
count costs O(V log V); unnecessary at these sizes, essential for larger ones (2044-style subset counts,
1994).

## Approaches

### 1. Count the AND of every ordered pair; for each third number add the counts of pair-ANDs disjoint from it

**Complexity.** O(n² + n · D) with `D ≤ 2¹⁶` distinct pair values.

**Choose it when** asked this question.

<!-- code: pair_and_counts -->

### 2. The same counts, but for each third number enumerate only the submasks of its complement

**Complexity.** O(n² + Σ 2^(zero bits of c)).

**Choose it when** practising submask enumeration.

<!-- code: submasks_of_complement -->

## The general form

*Count k-tuples with a bitwise or arithmetic condition: precompute the combinations of part of the tuple.*

- 982 Triples with Bitwise AND Equal To Zero.
- 454 4Sum II (pair sums against pair sums).
- 1442 Count Triplets That Can Form Two Arrays of Equal XOR.
- 2354 Number of Excellent Pairs (popcounts).
- 1178 Number of Valid Words for Each Puzzle (submask enumeration).

## Edge cases

- Zeros (everything involving a zero counts).
- All numbers sharing a bit (0).
- Repeated indices allowed (`(i, i, i)` counts when `nums[i] = 0`).
- A single element.

## Related problems

- 454 4Sum II, 1178, 78 Subsets (enumerating submasks).
