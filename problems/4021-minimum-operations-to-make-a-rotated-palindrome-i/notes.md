## The task

Two moves: raise one letter to the next one (`z` wraps to `a`), or move the first letter to the end. Return the fewest moves that make the string a
palindrome.

## Background

**Rotations are cheap to list.** Rotating `n` times gets the string back, so only 0 to `n − 1` left rotations are worth trying, and the raises can be
done after the rotations.

**One mirrored pair.** Two letters facing each other must become equal. Raising only goes forward, so either raise the first letter up to the second,
or the second up to the first, whichever is shorter around the alphabet. Pairs do not affect each other.

With `n ≤ 2000`, try each rotation and add up the pair costs.

## Approaches

### 1. Try every number of left rotations r (more than n - 1 is pointless); for that rotation, each mirrored pair of letters costs the shorter forward distance from one letter to the other; the answer is the smallest r plus pair costs

**Complexity.** O(n²).

<!-- code: rotation_plus_pairs -->

## The general form

*A cheap global move plus local fixes: try every setting of the global move, then fix each part on its own.*

- 4021 Minimum Operations to Make a Rotated Palindrome I.
- 1347 Minimum Number of Steps to Make Two Strings Anagram.

## Edge cases

- Already a palindrome (0).

## Related problems

- 1328.
