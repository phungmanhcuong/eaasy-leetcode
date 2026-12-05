## The task

Some rabbits in a forest were asked "how many **other** rabbits have your colour?", and their answers are
given. Return the minimum number of rabbits that could be in the forest (including those not asked).

## Background

**What one answer implies.** A rabbit that answers `x` belongs to a colour group of exactly `x + 1` rabbits.

**Which rabbits can share a group.** Only rabbits giving the **same** answer can have the same colour, and a
group of size `x + 1` holds at most `x + 1` of them. To minimise the total, pack the rabbits with the same
answer into as few groups as possible; every group counts in full, whether or not all its members were asked.

```text
c rabbits answered x   →   ⌈c / (x + 1)⌉ groups   →   ⌈c / (x + 1)⌉ · (x + 1) rabbits
```

Example: three rabbits answer 1 (groups of 2): two groups are needed, 4 rabbits.

**Ceiling division with integers.** `⌈c / s⌉ = (c + s − 1) / s` (integer division), or `−(−c // s)` in
Python: no floating point.

**One-pass variant.** Process the answers in order with, for each answer value, the number of free places left
in its currently open group: when there is none, open a new group (add `x + 1` to the total and leave `x`
places); otherwise take a place.

**Why groups for different answers never merge.** Members of one colour all see the same number of others, so
they all give the same answer: different answers mean different colours. That independence is what makes the
per-answer greedy optimal.

## Approaches

### 1. Count equal answers; c rabbits answering x fill ceil(c / (x + 1)) groups of x + 1

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: count_then_group -->

### 2. One pass: keep the number of free places left in the open group for each answer

**Complexity.** O(n) time, O(n) space.

**Choose it when** the answers arrive as a stream.

<!-- code: open_groups_one_pass -->

## The general form

*Group items by a key, then pack each group into containers of a size determined by the key:*

- 781 Rabbits in Forest (containers of size answer + 1).
- 1282 Group the People Given the Group Size They Belong To (output the groups).
- 2244 Minimum Rounds to Complete All Tasks (containers of 2 or 3).
- 1217, 2870 (counting per value with small case analysis).
- 846 Hand of Straights (groups of consecutive values).

## Edge cases

- Answer 0 (a rabbit alone: each such rabbit is its own colour).
- More equal answers than one group holds (several groups).
- Exactly a full group.

## Related problems

- 1282 Group the People Given the Group Size They Belong To, 2244, 846.
