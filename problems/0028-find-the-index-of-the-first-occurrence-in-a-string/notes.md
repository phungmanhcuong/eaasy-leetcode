## The task

Return the index of the first occurrence of `needle` in `haystack`, or −1 if there is none. This is what
`indexOf` / `str.find` do; the point is to implement it.

## Background

**The cost of the naive method.** Trying every start and comparing up to `m` characters costs O(n·m) in the worst
case (`aaaa…a` against `aa…ab`): after a long partial match fails, the naive method goes back in the text and
re-reads characters it has already seen.

**KMP: never go back in the text.** When `k` characters of the needle have matched and the next one fails, the
last `k` text characters are known: they *are* `needle[0..k-1]`. So where the needle could start next can be
computed from the needle alone, in advance. The best next alignment keeps the longest **border**: a proper prefix
of `needle[0..k-1]` that is also its suffix. The *failure table* stores the border length for every prefix.

```text
needle  a a b a a a c        after matching "aabaa" (k = 5) and failing:
fail    0 1 0 1 2 2 0        border of "aabaa" is "aa" -> continue with k = 2, same text position
```

The table is built by matching the needle against itself with the same loop.

**Rabin-Karp: compare numbers, not strings.** Read a window of `m` characters as a number in base B modulo a
prime. Sliding the window by one changes the number in O(1) (remove the leading digit, shift, add the new digit):
a *rolling hash*. Only when the window's hash equals the needle's hash are the strings compared.

## Approaches

### 1. Knuth-Morris-Pratt (failure table)

**Why it is linear.** `k` goes up by at most one per text character and every fallback makes it smaller, so the
total number of fallbacks is at most the number of increments: O(n) for the search, O(m) for the table.

**Complexity.** Time O(n + m) in the worst case, space O(m).

**Choose it when** a guaranteed bound is needed, or the failure table itself is the goal (459 Repeated Substring
Pattern, 1392 Longest Happy Prefix, 214 Shortest Palindrome).

<!-- code: kmp -->

### 2. Rabin-Karp rolling hash

**Complexity.** Expected O(n + m); a hash collision costs one extra O(m) comparison, and with a large prime they
are rare. The worst case (many collisions) is O(n·m). Space O(1).

**Choose it when** the idea extends better than KMP does: searching for **many** patterns of one length, finding
repeated substrings (187, 1044 with binary search on the length), or matching in two dimensions.

> [!NOTE]
> Java: `haystack.charAt(start) * high` multiplies a `char` by a `long`, so the product is a `long` below
> 2⁷ · 10⁹ and does not overflow; `+ MOD` keeps the result of the subtraction non-negative. Python's `%` already
> returns a non-negative value.

<!-- code: rolling_hash -->

### 3. Try every start

**Complexity.** O(n·m) worst case, O(n) on ordinary text. With n, m ≤ 10⁴ the worst case is about 10⁸ character comparisons.

**Choose it when** inputs are small; this is also what many standard libraries do for short needles.

<!-- code: brute_force -->

## The general form

*Find a pattern in a text without re-reading the text:*

| Tool | Idea | Also solves |
|---|---|---|
| KMP failure table | longest border of every prefix | periods of a string (459), prefix = suffix (1392) |
| Z-function | longest common prefix of the string and each suffix | the same family, often simpler to reason about |
| Rolling hash | windows as numbers | repeated DNA (187), longest duplicate substring (1044) |
| Aho-Corasick, tries | KMP for many patterns at once | word search in streams (1032) |

## Edge cases

- Needle longer than the haystack; equal strings.
- A partial match that overlaps the real match (`mississippi` / `issip`).
- A needle with repeated prefixes (`aaab`, `aabaaac`).
- The match at the last possible start.

## Related problems

- 459 Repeated Substring Pattern, 214 Shortest Palindrome, 1392 Longest Happy Prefix, 187 Repeated DNA Sequences,
  686 Repeated String Match.
