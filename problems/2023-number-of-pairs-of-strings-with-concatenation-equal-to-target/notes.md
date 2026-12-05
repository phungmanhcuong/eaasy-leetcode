## The task

Count the ordered pairs of **different** positions `(i, j)` such that `nums[i] + nums[j]` equals `target`.

## Background

**Cut the target.** Every pair splits the target into a prefix (`nums[i]`) and a suffix (`nums[j]`). For each cut
point, multiply how many strings equal the prefix by how many equal the suffix. If the two parts are the same text,
a string cannot pair with itself: use `c · (c − 1)`.

## Approaches

### 1. Count the strings; for every way to cut the target into a prefix and a suffix, add count(prefix) * count(suffix), minus the pairs that would use the same string twice

**Complexity.** O(n + |target|²).

<!-- code: prefix_suffix_counts -->

## The general form

*Pairs that join into a target: cut the target, multiply counts.*

- 2023 Number of Pairs of Strings With Concatenation Equal to Target.
- 1 Two Sum.

## Edge cases

- Prefix equal to suffix.

## Related problems

- 1.
