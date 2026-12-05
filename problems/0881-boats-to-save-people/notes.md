## The task

Each boat carries **at most two** people and at most `limit` weight. Return the minimum number of boats for
everyone (every person weighs at most `limit`).

## Background

**The heaviest person decides.** The heaviest remaining person needs a boat. Can anyone share it? If the
**lightest** remaining person does not fit alongside, nobody does: the heaviest goes alone. If the lightest
fits, pairing them is safe:

- the lightest person fits with *anyone* the heaviest could be replaced by, so using them up here cannot block
  a pairing that would otherwise exist (exchange argument: in any optimal solution, the heaviest's partner can
  be swapped for the lightest without breaking the limit of either boat).

So: sort, put one pointer at each end, and for every boat take the heaviest and, if possible, the lightest.

```text
while light <= heavy:
    if w[light] + w[heavy] <= limit:  light += 1
    heavy -= 1;  boats += 1
```

When the pointers meet, the one person left gets their own boat (the same loop handles it).

**Why "two per boat" matters.** With no bound on the number of passengers this is bin packing (NP-hard). The
limit of two makes it a matching problem with this simple greedy solution.

**Without sorting.** Weights are at most `limit ≤ 3·10⁴`: count the people per weight and run the same pairing
with two indices over the weight range: O(n + limit).

**Pattern: pair the extremes.** 1877 (minimise the maximum pair sum), 2491 (teams of equal skill), 455 and 870
(match smallest sufficient), 167 (two-sum on sorted input).

## Approaches

### 1. Sort; the heaviest person takes the lightest along if they fit together

**Complexity.** O(n log n) time for the sort.

**Choose it when** asked this question.

<!-- code: two_pointers_after_sort -->

### 2. The same pairing on a count per weight instead of a sort

**Complexity.** O(n + limit) time, O(limit) space.

**Choose it when** the weight range is small.

<!-- code: counting_by_weight -->

## The general form

*Greedy pairing from both ends of a sorted array:*

- 881 Boats to Save People (fewest pairs under a sum limit).
- 1877 Minimize Maximum Pair Sum in Array.
- 2491 Divide Players Into Teams of Equal Skill.
- 870 Advantage Shuffle, 455 Assign Cookies.
- 167 Two Sum II.

## Edge cases

- Nobody can share (one boat each).
- An odd number of people.
- People exactly at the limit.
- Three light people who would all fit by weight (still two per boat).

## Related problems

- 1877 Minimize Maximum Pair Sum in Array, 455 Assign Cookies, 2491, 167.
