## The task

Split `word1` into pieces. In each piece you may replace letters, swap two letters, and reverse the whole piece (at most once). Each letter takes
part in at most one operation of each kind. Return the fewest operations to turn `word1` into `word2`.

## Background

**Cost of one piece.** List the positions where the letter is wrong as pairs (have, want). A pair `(x → y)` and a pair `(y → x)` can be fixed
together by one swap; every other wrong position needs one replacement. So the cost is (wrong positions) − (such matched pairs).

Reversing first costs 1 more but may help; take the cheaper of "as is" and "reversed".

**Split DP.** `best[j]` is the fewest operations for the first `j` letters: try every last piece.

## Approaches

### 1. best[j] = fewest operations for the first j letters; the last piece costs the fewer of 'fix it as is' and '1 + fix it reversed', where fixing a piece is: mismatches minus the pairs (a->b, b->a) that one swap can fix together

**Complexity.** O(n³).

<!-- code: piece_cost_dp -->

## The general form

*Split a string and pay a cost per piece: DP over the split point, with a cost function for one piece.*

- 3579 Minimum Steps to Convert String with Operations.
- 1278 Palindrome Partitioning III.

## Edge cases

- Already equal (0).
- Reversing the whole word helps.

## Related problems

- 1278.
