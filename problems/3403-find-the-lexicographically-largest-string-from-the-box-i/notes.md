## The task

Split `word` into `numFriends` non-empty parts in every possible way. All parts from all splits go into a box. Return the largest part in
dictionary order.

## Background

**Which parts are possible?** Any piece of the word can be a part, as long as it leaves room for the other friends: at most `n − numFriends + 1`
letters.

**Longer is never worse.** A piece and a longer piece with the same start: the longer one is the same with letters added at the end, so it is at
least as large. So for each start, take the longest allowed piece, and keep the largest.

With only one friend, the only part is the whole word.

## Approaches

### 1. With more than one friend, any part can be as long as n - numFriends + 1 (the others need one letter each); for each start, take the longest allowed piece and keep the largest

**Complexity.** O(n²) for the string compares.

<!-- code: longest_from_each_start -->

## The general form

*Largest substring in dictionary order: it starts somewhere and runs as long as allowed.*

- 3403 Find the Lexicographically Largest String From the Box I.
- 1163 Last Substring in Lexicographical Order.

## Edge cases

- `numFriends = 1` (the whole word).
- All letters equal.

## Related problems

- 1163.
