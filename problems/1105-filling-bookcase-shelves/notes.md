## The task

Books `[thickness, height]` must be placed **in the given order** on shelves of width `shelfWidth`. A
shelf's height is that of its tallest book. Return the minimum total height of the bookcase.

## Background

**Order is fixed, so shelves are consecutive blocks: partition DP.** Let `best[i]` be the minimum height
for the first `i` books. The last shelf holds some suffix `j … i` of them (as long as the widths fit):

```text
best[i] = min over j with width(j..i) ≤ shelfWidth of  best[j − 1] + max height(j..i)
```

Extend `j` leftwards while maintaining the running width and the running maximum height; stop as soon as
the width is exceeded.

**Greedy is wrong.** "Put as many books as fit on the current shelf" fails: `[1,1], [1,10], [1,10]` with
width 2 is best as `[1,1] | [1,10], [1,10]` (height 11), while the greedy packing `[1,1], [1,10] | [1,10]`
gives 20. A tall book prefers the company of other tall books.

**Cost.** O(n²) in the worst case; in practice the inner loop stops after at most `shelfWidth` books.

**Same recurrence, different cost of a block:** 1043 (block maximum × length), 139 / 140 (block must be a
word), 68-style line breaking, 1335 (blocks with a count constraint), 2052 (sentence splitting with a cost
on the leftover space).

## Approaches

### 1. DP over prefixes: choose how many of the last books share the final shelf (width permitting); the shelf costs its tallest book

**Complexity.** O(n²) time, O(n) space.

<!-- code: dp_last_shelf -->

## The general form

See [problem 1043](../1043-partition-array-for-maximum-sum/README.md): cut a sequence into consecutive
pieces, each scored on its own.

- 1105 Filling Bookcase Shelves.
- 1043 Partition Array for Maximum Sum.
- 2052 Minimum Cost to Separate Sentence Into Rows.
- 1335 Minimum Difficulty of a Job Schedule.
- 139 Word Break.

## Edge cases

- One book.
- Every book as wide as the shelf (one per shelf).
- All books fit on one shelf.
- A tall book that is better isolated or grouped with other tall ones.

## Related problems

- 1043, 1335, 139 Word Break.
