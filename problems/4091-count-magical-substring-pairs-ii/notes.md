## The task

Same as [4090](../4090-count-magical-substring-pairs-i/) with up to 10⁵ letters: count the triples `i ≤ j < k` where `s[i..j]` and `s[j + 1..k]` have
the same number of different letters.

## Background

**Counting left pieces fast.** Fix the end `j`. Take each letter's last position at or before `j`, sorted from nearest to farthest: `p₁ > p₂ > …`. A
piece starting at `i` contains `d` different letters exactly when `p_(d+1) < i ≤ p_d`. So `p_d − p_(d+1)` pieces have `d` letters (with `p` past the
last letter set to −1). That is at most 26 numbers per position.

**Right pieces** work the same way with each letter's next position from `j + 1` on.

**Combine.** For each split, add `left[d] · right[d]` over `d = 1 .. 26`. The total can reach about 10¹⁴, so use 64-bit integers.

## Approaches

### 1. For substrings ending at j, the number of different letters changes only at each letter's last position before j, so the count of substrings with d different letters is a gap between two of those positions (26 at most); do the same for substrings starting at j + 1 with next positions, and add left[d] * right[d] for every split

**Complexity.** O(26 · n · log 26).

<!-- code: distinct_by_last_positions -->

## The general form

*Count substrings ending (or starting) at a point by number of distinct letters: the counts are gaps between each letter's nearest positions.*

- 4091 Count Magical Substring Pairs II.
- 2262 Total Appeal of A String.

## Edge cases

- All letters equal (each side has only `d = 1`).

## Related problems

- 4090, 2262.
