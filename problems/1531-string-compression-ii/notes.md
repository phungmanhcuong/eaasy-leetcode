## The task

Run-length encoding writes each block of equal letters as the letter followed by its count (if the count is
more than 1): `aaabcccd` → `a3bc3d`. You may delete up to `k` letters first. Return the shortest possible
encoded length.

## Background

**Decide at the first letter of what is left.** For position `i` with `left` deletions still allowed, either:

- **delete** `s[i]`: continue at `i + 1` with one deletion fewer; or
- **keep** `s[i]` and let it start a group. Walk to the right: letters equal to `s[i]` join the group, and
  letters that differ must be deleted (so the group is not broken). Stopping after position `j`, the group
  costs its encoded length, and the rest is solved from `j + 1`.

```text
best[i][left] = min( best[i+1][left−1],
                     min over j of  length(group) + best[j+1][left − deleted] )
```

**Why delete letters in the middle?** Removing a `b` from `aaabaaa` joins two groups: `a6` (2 letters) is
shorter than `a3ba3` (5 letters).

**The group's length** is 1 for a single letter, 2 for counts 2–9, 3 for 10–99, 4 for 100.

**Size.** `n ≤ 100`, `k ≤ 100`: about 100 · 100 · 100 = 10⁶ steps.

**Related:** 443 (string compression), 664 (strange printer), 312.

## Approaches

### 1. best[i][k] = shortest encoding of s[i:] with k deletions left: delete s[i], or make s[i] start a group and extend it over later equal letters, deleting the different letters in between

**Complexity.** O(n² · k) time, O(n · k) space.

<!-- code: dp_group_from_here -->

## The general form

*Delete items to make groups as long as possible: DP that lets one item start a group and absorb later
equal items.*

- 1531 String Compression II.
- 443 String Compression.
- 664 Strange Printer.

## Edge cases

- Deleting everything (0).
- A count growing from 9 to 10 (one more digit).
- Joining two groups by deleting what is between them.

## Related problems

- 443, 664.
