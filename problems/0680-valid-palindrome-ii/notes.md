## The task

Decide whether a string can become a palindrome after deleting **at most one** character.

## Background

**The ordinary check, with one allowance.** Compare the two ends and move inwards (problem 125). While the
ends match, nothing needs deciding: matched ends can always be kept. At the **first mismatch** `s[lo] ≠ s[hi]`,
at least one of these two characters must be deleted, so there are exactly two possibilities:

```text
delete s[lo]  →  s[lo+1 … hi] must be a palindrome
delete s[hi]  →  s[lo … hi−1] must be a palindrome
```

Each is a plain palindrome check. Total work: one pass up to the mismatch plus at most two passes over the
rest: **O(n)**.

**Both branches must be tried.** A greedy rule such as "skip the left one if `s[lo+1] == s[hi]`" is wrong: both
skips can look plausible for one step and only one of them succeed
(`…cupuufxoo…` in the long test, or `abbab`). Trying both costs at most 2n.

**Why matching ends can be kept greedily.** If a solution deletes one of two matching ends, there is another
solution that deletes its twin instead or deletes nothing there; the outer pair never needs to be broken. So
the scan may advance over matches without branching.

**Generalising to k deletions.** The recursive form carries a budget: on a mismatch spend one deletion and try
both sides. That costs O(2ᵏ · n); for larger `k` the right tool is a DP (the string needs
`n − LPS` deletions, problem 516 / 1216).

The same "first violation, constant branching" plan solved 665 (non-decreasing array with one change).

## Approaches

### 1. Two pointers; at the first mismatch try skipping the left or the right character

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_pointers_one_skip -->

### 2. Recursive check with a budget of deletions (generalises to k)

**Complexity.** O(2ᵏ · n) for a budget of k; here k = 1.

**Choose it when** the follow-up asks for more deletions.

<!-- code: recursive_with_budget -->

## The general form

See [problem 665](../0665-non-decreasing-array/README.md): one violation may be forgiven.

- 125 Valid Palindrome (no allowance).
- 680 Valid Palindrome II (one deletion).
- 1216 Valid Palindrome III (k deletions: longest palindromic subsequence).
- 2330 Valid Palindrome IV (one or two replacements: count mismatching pairs).
- 161 One Edit Distance.

## Edge cases

- Already a palindrome.
- The character to delete is the first or the last.
- Only one of the two skips works.
- Two independent mismatches (false).

## Related problems

- 125 Valid Palindrome, 1216 Valid Palindrome III, 516 Longest Palindromic Subsequence, 665.
