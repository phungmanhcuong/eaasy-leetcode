## The task

One operation deletes the last letter of a string (a string must keep at least 1 letter). Return the fewest operations to make
three strings equal, or −1.

## Background

**Deleting from the right leaves a prefix.** So the strings can only become equal on a prefix they all share. Keep the longest
shared prefix and delete everything after it.

If the very first letters differ, it is impossible.

## Approaches

### 1. Deleting from the right keeps a prefix, so the strings can only meet on their common prefix; keep the longest one and delete the rest

**Complexity.** O(n).

<!-- code: common_prefix -->

## The general form

*Deleting only from the end: the answer depends on the longest common prefix.*

- 2937 Make Three Strings Equal.
- 14 Longest Common Prefix.

## Edge cases

- First letters differ (−1).

## Related problems

- 14.
