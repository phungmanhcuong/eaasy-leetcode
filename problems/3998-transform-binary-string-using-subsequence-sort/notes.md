## The task

One move picks some positions of the binary string `s` and sorts the letters at those positions (0s first). For each pattern in `strs` (with `?` for
"either"), can the `?`s be filled so that `s` can be turned into it?

## Background

**What sorting can do.** Sorting only moves 0s to the left (and 1s to the right); it never changes how many 1s there are. So `s` can become `t` exactly
when:

- they have the same number of 1s, and
- every prefix of `t` has at least as many 0s as the same prefix of `s`.

Both conditions are also enough: one sort on the right positions can move each 0 to its new place.

**Filling the `?`s.** The number of 1s fixes how many `?` must be 1. To give every prefix as many 0s as possible, make the first `?`s 0 and the last ones
1. If even this filling fails the prefix test, nothing works.

## Approaches

### 1. Sorting parts of the string only moves 0s to the left, so s can become t exactly when they have the same number of 1s and every prefix of t has at least as many 0s as the same prefix of s; fill the ? with 0s first and the needed 1s at the end, which gives every prefix the most 0s possible, then check

**Complexity.** O(n · q).

<!-- code: zeros_move_left -->

## The general form

*"Can moves of type X reach t?": find what never changes (the count of 1s) and what can only grow (0s in each prefix).*

- 3998 Transform Binary String Using Subsequence Sort.
- 1585 Check If String Is Transformable With Substring Sort Operations.

## Edge cases

- Too many fixed 1s, or too few `?` to reach the count (false).

## Related problems

- 1585.
