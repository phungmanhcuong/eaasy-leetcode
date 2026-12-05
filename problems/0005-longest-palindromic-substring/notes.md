## The task

Return the longest contiguous part of a string that reads the same forwards and backwards. When several have the
same length, any one of them is accepted.

## Background

**A palindrome is defined from the inside out.** `s[i..j]` is a palindrome exactly when its two end characters are
equal and the part between them, `s[i+1..j-1]`, is a palindrome. Two consequences:

- **Centres.** Every palindrome has a centre, and there are only `2n − 1` of them: `n` characters (odd length) and
  `n − 1` gaps between characters (even length). Growing outwards from a centre finds the longest palindrome there.
- **Sub-structure.** Whether an interval is a palindrome depends on a shorter interval: a table over intervals
  (*interval dynamic programming*) can be filled from short to long.

**Mirror symmetry** is the extra idea behind the linear algorithm: inside a known palindrome, what is true to the
left of its centre is true to the right, so work already done on the left can be copied.

## Approaches

### 1. Expand around each centre

For each of the `2n − 1` centres, move two pointers outwards while the characters match.

**Complexity.** Time O(n²) in the worst case (`aaaa…`), but close to O(n) on ordinary text because most
expansions stop at once. Space O(1).

**Choose it when** asked this question: short, no memory, fast enough for the limits (n ≤ 1000).

<!-- code: expand_center -->

### 2. Manacher's algorithm

Put a separator between all characters (`aba` → `#a#b#a#`) so that every palindrome has odd length and one loop
handles both kinds. Keep the palindrome that reaches furthest to the right, `[center − r, center + r]`. For a new
position `i` inside it, the mirror position `2·center − i` was computed before; its radius is valid for `i` too, up
to the border `right`. Start from that value and expand only beyond `right`.

**Why it is linear.** Each successful comparison in the `while` loop pushes `right` forward, and `right` only moves
forward, at most `2n` times in total.

**Complexity.** Time O(n), space O(n).

**Choose it when** the string is long (10⁵ and more) or when the radius at *every* centre is wanted, for example to
count all palindromic substrings (647) or for shortest-palindrome questions (214).

<!-- code: manacher -->

### 3. Table over all intervals

`pal[i][j] = (s[i] == s[j]) and (j − i < 2 or pal[i+1][j−1])`. Fill it with `i` going down so that row `i + 1` is
ready.

**Complexity.** Time and space O(n²). In Python this is the slowest of the three by a wide margin.

**Choose it when** the table itself is needed afterwards: palindrome partitioning (131, 132) asks "is `s[i..j]` a
palindrome?" many times.

<!-- code: dp_table -->

## The general form

*Questions about palindromic parts of a string:*

| Wanted | Tool |
|---|---|
| the longest one (5), how many (647) | expand around centres, or Manacher |
| "is `s[i..j]` a palindrome?" asked many times (131, 132) | the interval table |
| the longest palindromic **subsequence** (516; characters need not be adjacent) | interval DP with `max` instead of `and` |
| the shortest text to add in front (214) | Manacher or KMP on `s + '#' + reverse(s)` |

The interval-DP shape (answer for `[i, j]` from `[i+1, j−1]`, `[i+1, j]`, `[i, j−1]`) returns in matrix-chain and
"burst balloons" problems (312).

## Edge cases

- One character; no two equal neighbours (any single character is an answer).
- Even-length palindromes (`bb`): forgetting the gap centres is the classic bug.
- The whole string; all characters equal.

## Related problems

- 647 Palindromic Substrings, 516 Longest Palindromic Subsequence, 131 Palindrome Partitioning,
  214 Shortest Palindrome, 9 Palindrome Number, 125 Valid Palindrome.
