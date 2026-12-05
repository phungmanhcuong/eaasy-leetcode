## The task

`jewels` lists the types of stone that are jewels (distinct characters, case-sensitive); `stones` lists the
stones you have. Count how many of your stones are jewels.

## Background

**Membership testing is what a hash set is for.** Checking each stone against the string of jewels costs
O(j) per stone; a set makes each check O(1):

```text
set(jewels);   count the stones c with c ∈ set          O(j + s)
```

With at most 50 characters each, the quadratic version is equally fine; the point is the habit: *"is this one
of those?" asked many times → build a set once.*

**Case sensitivity.** `'a'` and `'A'` are different characters and therefore different types: no
normalisation.

**For a fixed small alphabet** a boolean array indexed by the character code (128 entries for ASCII), or a
bitmask over 52 letters, is a set with no hashing at all.

**Counting the other way round** (for each jewel, count it among the stones) is correct because the jewel
characters are distinct; with duplicates in `jewels` it would double count.

## Approaches

### 1. Put the jewel types in a set; count the stones that are in it

**Complexity.** O(j + s) time, O(j) space.

**Choose it when** asked this question.

<!-- code: jewel_set -->

### 2. For each jewel type count its occurrences among the stones

**Complexity.** O(j·s) time, O(1) space.

<!-- code: count_per_jewel -->

## The general form

*Build a set once, test membership many times:*

- 771 Jewels and Stones.
- 217 Contains Duplicate, 349 Intersection of Two Arrays.
- 1 Two Sum (a map instead of a set).
- 2351 First Letter to Appear Twice, 1832 Check if the Sentence Is Pangram.
- 383 Ransom Note (counts instead of membership).

## Edge cases

- Upper- and lower-case versions of the same letter (different types).
- No jewels among the stones.
- Every stone a jewel.

## Related problems

- 349 Intersection of Two Arrays, 383 Ransom Note, 217 Contains Duplicate.
