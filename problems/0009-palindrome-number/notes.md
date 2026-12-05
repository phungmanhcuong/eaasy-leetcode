## The task

Decide whether an integer reads the same from left to right and from right to left. Negative numbers do not
(`-121` reads `121-`). The follow-up asks for a solution that does not convert the number to text.

## Background

A palindrome check compares the first half with the reversed second half. For a number, the second half is easy to
reach (the low digits, by `% 10`) and the first half is what remains after removing them (by `/ 10`).

**Why reverse only half.** Reversing the whole number (problem 7) can overflow: `2147483647` reversed does not fit
in 32 bits. Half of the digits always fits, so no overflow test is needed. Looking for the version of an operation
that *cannot* fail, instead of guarding one that can, is a design habit worth copying.

**When is the middle reached?** No digit count is needed: move digits from `x` to `half` until `x ≤ half`. At that
moment the two have the same number of digits, or `half` has one more (the middle digit of an odd-length number).

## Approaches

### 1. Reverse only the lower half

Reject negatives and numbers ending in 0 (other than 0). Move digits from `x` into `half` while `x > half`. Then
compare `x == half` (even length) or `x == half / 10` (odd length; the middle digit equals itself).

**Why the trailing-zero test is needed.** For `x = 10` the loop ends with `x = 0, half = 1`, and `x == half / 10`
would wrongly be true. A number ending in 0 would have to start with 0, which only 0 does.

**Complexity.** Half of the digits are processed: O(log₁₀ x) time, O(1) space.

**Choose it when** asked the follow-up, or in a language with fixed-width integers.

<!-- code: reverse_half -->

### 2. Compare the decimal text with its reverse

Convert to text and compare from both ends. The minus sign makes negative numbers fail without a special test.

**Complexity.** O(number of digits) time and space.

**Choose it when** clarity matters more than the follow-up.

<!-- code: via_string -->

## The general form

*Check a sequence against its own reverse without storing a second copy:* reverse the second half in place,
compare, and (if the data must stay intact) reverse it back.

- **Number:** this problem.
- **Linked list (234):** find the middle with slow/fast pointers, reverse the second half, compare.
- **String with a filter (125) or with one deletion allowed (680):** two pointers from both ends; no reversal is
  needed because both ends are reachable.

## Edge cases

- Negative numbers; 0; single digits.
- Numbers ending in 0 (`10`, `1000`).
- Odd and even digit counts; the largest 32-bit values.

## Related problems

- 7 Reverse Integer, 125 Valid Palindrome, 234 Palindrome Linked List, 680 Valid Palindrome II,
  5 Longest Palindromic Substring.
