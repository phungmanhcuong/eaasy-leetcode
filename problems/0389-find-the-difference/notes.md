## The task

String `t` is string `s` shuffled, with one extra letter inserted somewhere. Return that letter.

## Background

`t` and `s` are the same multiset of letters except for one extra element. Any quantity that **adds up over
elements and can be undone** isolates it, with no table at all:

**XOR.** `x ^ x = 0`, and XOR is commutative and associative, so XOR-ing all characters of both strings makes
every matched pair vanish and leaves the extra one. This is problem 136 (Single Number) applied to the
concatenation `s + t`: every letter occurs an even number of times except one.

**Sum.** `sum(t) − sum(s)` is the code of the extra letter. Equally simple; in general sums can overflow where
XOR cannot (not an issue for a thousand letters).

**Counting** (a 26-entry table: add for `t`, subtract for `s`, find the +1) also works and is what generalises
when *several* letters are added or the question is which letters differ.

The shuffle is a distraction: none of the three methods looks at positions.

## Approaches

### 1. XOR all characters of both strings: the pairs cancel

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: xor -->

### 2. Difference of the two sums of character codes

**Complexity.** O(n) time, O(1) space.

**Choose it when** you want the arithmetic version.

<!-- code: sum_difference -->

## The general form

See the tables in problems 136 (XOR cancellation) and 268 (expected total minus actual total). *One element
differs between two collections:*

- 389 Find the Difference (one extra).
- 268 Missing Number (one missing from a known range).
- 136 Single Number (one unpaired).
- 1720 Decode XORed Array, 2433 (undo a running XOR).
- 242 Valid Anagram (no difference at all: compare counts).

## Edge cases

- `s` empty.
- The extra letter is one that already occurs in `s`.

## Related problems

- 136 Single Number, 268 Missing Number, 242 Valid Anagram, 383 Ransom Note.
