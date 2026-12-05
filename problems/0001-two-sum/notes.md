## The task

Given a list of integers and a target, return the positions of the two numbers that add up to the target. Exactly
one such pair exists, and one position may not be used twice. The two positions may be returned in any order.

## Background

The question behind this problem is: *"for the value in my hand, have I already seen its partner?"* The partner of
`x` is fixed: it is `target - x`. So the search for a pair becomes a search for one known value, and the three
approaches differ only in how they do that search:

| How the partner is found | Cost of one search | Whole run |
|---|---|---|
| scan the rest of the list | O(n) | O(n²) |
| binary structure given by sorting (two pointers) | O(1) amortised after an O(n log n) sort | O(n log n) |
| hash map of what was seen | O(1) expected | O(n) |

A hash map trades memory for time: it stores each value once and answers "is this value present, and where?" in
constant expected time. That trade is the most common first step in array problems.

## Approaches

### 1. Hash map, one pass

Walk the list once. Before storing the current value, ask the map for its partner `target - x`. If the partner is
there, the pair is found; if not, store the current value with its position and move on.

**Why it is correct.** Take the answer pair at positions `i < j`. When the walk reaches `j`, position `i` is already
in the map, so the lookup succeeds. Looking up *before* storing means a value never pairs with itself, which is what
keeps `[3, 2, 4]` with target 6 from answering `[0, 0]`. Two equal values (`[3, 3]`) work because the first one is
stored before the second one asks.

**Complexity.** Time O(n): one lookup and one insert per value. Space O(n) for the map.

**Choose it when** the list is unsorted and positions are wanted. This is the standard answer.

<!-- code: hash_map -->

### 2. Sort, then two pointers

Sort the positions by their value. Put one pointer on the smallest value and one on the largest. If their sum is too
small, only a larger left value can help, so move the left pointer up; if it is too large, move the right pointer
down.

**Why it is correct.** When the sum of the smallest and largest remaining values is below the target, the smallest
value cannot be part of any pair (its best partner is already too small), so dropping it loses nothing. The mirror
argument holds for the largest value. Every step drops one value that cannot be in the answer.

**Complexity.** Time O(n log n) for the sort; the pointer walk is O(n). Space O(n) for the sorted positions.

**Choose it when** the input is already sorted (then it is O(n) time and O(1) space, see problem 167), or when the
same sorted data answers many questions, as in 3Sum (problem 15).

> [!NOTE]
> The Java version adds the two values as `long`. With values near ±10⁹ the sum fits an `int`, but the habit is
> cheap and saves the day in the many problems where it does not.

<!-- code: sort_two_pointers -->

### 3. Brute force, every pair

Try every pair `i < j`.

**Complexity.** Time O(n²), space O(1).

**Choose it when** the list is tiny, or as the reference version in a test that compares a fast solution against a
simple one on random inputs.

<!-- code: brute_force -->

## The general form

*"Find elements whose combination hits a target"*:

- **k = 2, unsorted:** hash map of seen values (this problem). The same idea counts pairs (store counts instead of
  positions), finds pairs with a given difference (`x - k`), or pairs whose sum is divisible by `k` (store
  remainders).
- **k = 2, sorted:** two pointers from both ends.
- **k = 3 and more:** fix `k - 2` values with loops, finish with two pointers on the sorted rest: O(n^(k-1)).
- **Sub-array with a given sum:** the "values" become prefix sums, and the partner of the current prefix `p` is
  `p - target` (problem 560).

The reusable sentence: *turn "find a pair" into "look up one known partner", then choose the lookup structure.*

## Edge cases

- Two equal values that form the answer (`[3, 3]`, target 6).
- A value that is exactly half of the target and appears once: it must not pair with itself.
- Negative numbers and a zero target.

## Related problems

- 15 3Sum, 18 4Sum: the k > 2 form.
- 167 Two Sum II: sorted input, two pointers in O(1) space.
- 560 Subarray Sum Equals K: the same lookup on prefix sums.
