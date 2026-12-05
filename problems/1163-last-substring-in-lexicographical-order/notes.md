## The task

Return the lexicographically largest **substring** of `s` (`|s|` up to 4 · 10⁵).

## Background

**The answer is a suffix.** Extending a substring to the end of the string never makes it smaller (a string
is smaller than any of its extensions). So the task is: **find the largest suffix.**

**Direct comparison is quadratic.** Comparing suffixes pairwise costs O(n) each; `"aaaa…a"` makes every
comparison long. Restricting to suffixes that start with the largest letter helps in practice but not in
the worst case.

**Linear two-pointer algorithm.** Keep two candidate starts `i < j` and the length `k` of their common
prefix (`s[i..i+k) = s[j..j+k)`). Compare `s[i + k]` with `s[j + k]`:

- **equal**: `k += 1`;
- **`s[i+k] > s[j+k]`**: the suffix at `i` beats the suffix at `j`. Moreover, for every `t ≤ k`, the
  suffix at `i + t` beats the suffix at `j + t` (they share `k − t` characters and then the same decisive
  pair). So all starts `j … j + k` are dead: `j = j + k + 1`;
- **`s[i+k] < s[j+k]`**: symmetrically all starts `i … i + k` are dead: `i = max(i + k + 1, j)`, and the
  challenger restarts at `i + 1`.

Every step either extends `k` or jumps a pointer past `k + 1` positions: O(n) total. When `j + k` reaches
the end, `i` is the best start.

**Relation to known algorithms.** This is the comparison scheme of the **minimal (or maximal) rotation**
algorithm and of Duval's Lyndon factorisation; the largest suffix can also be read off a suffix array in
O(n log n), which is heavier.

## Approaches

### 1. Two candidate start positions compared character by character; the loser jumps past everything already compared

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** asked this question.

<!-- code: two_candidates -->

### 2. Among the suffixes starting with the largest letter, take the largest by direct comparison

**Complexity.** O(n²) in the worst case (marked slow); the reference implementation.

<!-- code: compare_all_suffixes -->

## The general form

*Extreme suffix or rotation of a string in linear time: two candidates and a shared-prefix counter.*

- 1163 Last Substring in Lexicographical Order (largest suffix).
- 899 Orderly Queue (smallest rotation for k = 1).
- 796 Rotate String, 1625 Lexicographically Smallest String After Applying Operations.
- 3403 Find the Lexicographically Largest String From the Box I (built on this problem).

## Edge cases

- All letters equal (the whole string).
- Several occurrences of the largest letter with long common continuations.
- A single character.
- The largest letter at the end.

## Related problems

- 899 Orderly Queue, 3403, 796.
