## The task

Choose two non-overlapping substrings of **odd** length that are both palindromes. Return the largest product of
their lengths.

## Background

**Split the string in two.** The two palindromes lie on different sides of some split point. So for every index,
we want the longest odd palindrome **ending at or before** it and the longest **starting at or after** the next
index. Then try every split.

**Manacher's algorithm** finds, for every centre, the longest odd palindrome around it in O(n) total, by reusing
what it already knows about mirror positions.

**From centres to ends.** A centre with radius `r` gives a palindrome ending at `c + r − 1`. Shorter palindromes
with the same centre also exist (trim one letter from each end): so the best palindrome ending at `i` is at least
"the best ending at `i + 1`, minus 2". One backward pass handles that, then a running maximum turns "ending exactly
at" into "ending at or before". The same in the other direction for starts.

## Approaches

### 1. Manacher's algorithm gives the longest odd palindrome around every centre; from it build the best palindrome ending at or before each index and starting at or after it; try every split point

**Complexity.** O(n) time and space.

<!-- code: manacher_split -->

## The general form

*Two non-overlapping best pieces: best-before and best-after tables, then try every split.*

- 1960 Maximum Product of the Length of Two Palindromic Substrings.
- 5 Longest Palindromic Substring (Manacher's algorithm).
- 1031 Maximum Sum of Two Non-Overlapping Subarrays.

## Edge cases

- Two letters (1 × 1).
- One long palindrome (it must be split).

## Related problems

- 5, 1031.
