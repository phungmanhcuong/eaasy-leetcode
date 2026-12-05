## The task

Write the positive integers one after another: `123456789101112131415…`. Return the n-th digit of this infinite
sequence (1-indexed), for n up to 2³¹ − 1.

## Background

Walking through the numbers one by one takes O(n) steps: hopeless for n in the billions. The sequence has a
regular **block structure** that can be skipped in bulk.

**Blocks by number length.**

```text
1-digit numbers:  1 … 9          9 numbers × 1 digit  =         9 digits
2-digit numbers:  10 … 99       90 numbers × 2 digits =       180 digits
3-digit numbers:  100 … 999    900 numbers × 3 digits =     2 700 digits
k-digit numbers:  9·10^(k−1) numbers × k digits
```

**Three steps.**

1. **Find the block.** Subtract whole blocks from `n` while `n` is larger than the block's digit count. What
   remains is a 1-based position `r` inside the block of `length`-digit numbers.
2. **Find the number.** Every number in the block has the same length, so the position decides the number by
   division: `number = first + (r − 1) / length`, where `first = 10^(length−1)`.
3. **Find the digit.** `(r − 1) mod length` is its index inside the number, counted from the left.

```text
n = 11:   11 > 9 → r = 2, length 2, first 10
          number = 10 + (2 − 1) / 2 = 10,    index = (2 − 1) mod 2 = 1    → digit '0'
```

**The `− 1`.** Positions are 1-based, division wants 0-based offsets: converting once (`r − 1`) and then using
plain `/` and `%` is the reliable way to avoid off-by-one errors at block and number boundaries. Test exactly
those boundaries: 9, 10, 189, 190.

**Overflow.** `length × count` reaches 9 × 9·10⁸ = 8.1·10⁹ in the 9-digit block: beyond 32 bits. Use `long`.

The same *"skip whole groups by counting them, then index inside the group"* reasoning solves many
"k-th element of a huge implicit sequence" problems.

## Approaches

### 1. Skip whole blocks of 1-digit, 2-digit, ... numbers, then locate the number and the digit

**Complexity.** O(log n) (at most 10 blocks).

**Choose it when** asked this question.

<!-- code: digit_blocks -->

### 2. Write the numbers out until the n-th digit is reached

**Complexity.** O(n): only for small n (marked slow); it is the reference for the tests.

<!-- code: concatenate -->

## The general form

*The k-th item of an implicit, structured sequence: count whole groups and skip them.*

- 400 Nth Digit (groups = numbers of equal length).
- 60 Permutation Sequence (groups = permutations with the same first element: factorials).
- 440 K-th Smallest in Lexicographical Order (groups = subtrees of the digit trie).
- 779 K-th Symbol in Grammar, 1545 Find Kth Bit in Nth Binary String (groups = halves of a recursive string).
- 233 Number of Digit One, 357 (count per digit position / per length).

## Edge cases

- The last digit of a block and the first digit of the next (9 | 10, 189 | 190).
- Digits inside multi-digit numbers (not only the first).
- The largest n (64-bit products).

## Related problems

- 60 Permutation Sequence, 440 K-th Smallest in Lexicographical Order, 233 Number of Digit One, 357.
