## The task

Return the sum of the Hamming distances (problem 461) between **all pairs** of numbers in an array.

## Background

Computing the distance for each of the n(n − 1)/2 pairs is O(n²): 5·10⁷ pairs for n = 10⁴, each needing a
population count. The total can be reorganised.

**Swap the order of summation: count per bit position.** The Hamming distance of a pair is a sum over bit
positions ("does this position differ?"). So

```text
Σ over pairs Σ over bits [pair differs at bit]   =   Σ over bits ( number of pairs that differ at this bit )
```

Bit positions are **independent**. At one position, a pair differs exactly when one number has a 1 and the other
a 0. With `c` numbers having a 1 and `n − c` having a 0:

```text
pairs that differ at this bit = c · (n − c)
```

One pass over the array per bit: O(31·n).

**The technique: contribution counting.** Instead of asking "what does each pair contribute?", ask "how many
pairs does each elementary feature (here, a bit position) contribute to?". The same reversal turns many O(n²)
sums into linear ones:

- sum of all subarray sums / minimums (each element's contribution: 907, 2104);
- sum of distances between all pairs of points on a line (each gap is crossed by `left × right` pairs);
- sum of XOR over all pairs or subsets (per-bit counts again: 1863, 2425);
- 828 / 2262 (each character's contribution to all substrings).

## Approaches

### 1. For each bit position: (numbers with a 1) * (numbers with a 0) pairs differ there

**Complexity.** O(31·n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: per_bit_count -->

### 2. XOR every pair and count the bits

**Complexity.** O(n²): too slow at the limits in Python (marked slow); the reference for the tests.

<!-- code: all_pairs -->

## The general form

*Sum a quantity over all pairs (or subarrays) by summing each feature's contribution:*

| Problem | Feature | Contribution |
|---|---|---|
| 477 Total Hamming Distance | bit position | ones × zeros |
| 1863 Sum of All Subset XOR Totals | bit position | 2ⁿ⁻¹ if any number has the bit |
| 907 Sum of Subarray Minimums | element | (subarrays in which it is the minimum) × value |
| 2063 Vowels of All Substrings | character | substrings that contain it |
| 1685 Sum of Absolute Differences in a Sorted Array | element | prefix sums on both sides |

## Edge cases

- One element (no pairs).
- All elements equal (0).
- Duplicates (pairs of equal numbers contribute 0, pairs across groups count multiply).

## Related problems

- 461 Hamming Distance, 1863 Sum of All Subset XOR Totals, 907 Sum of Subarray Minimums, 421.
