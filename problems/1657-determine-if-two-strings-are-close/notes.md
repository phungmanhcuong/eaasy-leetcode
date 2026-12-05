## The task

Two operations are allowed, as often as you like: swap any two letters' positions; or swap two letters
everywhere (every `a` becomes `b` and every `b` becomes `a`). Can `word1` be turned into `word2`?

## Background

**What do the operations change?**

- Swapping positions changes the order only. So the **order never matters**: only the letter counts do.
- Swapping two letters everywhere swaps their counts. So the counts can be **handed around** between the
  letters that are present, but no new letter can appear.

**So the strings are "close" exactly when:**

1. they use the **same set of letters**, and
2. their counts, sorted, are the **same list**.

## Approaches

### 1. Swapping positions keeps the letter counts; swapping letter names permutes the counts; so the strings are close iff they use the same letters and the same multiset of counts

**Complexity.** O(n) time, O(26) space.

<!-- code: letters_and_counts -->

## The general form

*"Can A become B with these operations?": find what the operations cannot change, and compare that.*

- 1657 Determine if Two Strings Are Close.
- 242 Valid Anagram.

## Edge cases

- Different lengths.
- The same counts but a different letter set.

## Related problems

- 242.
