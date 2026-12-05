## The task

Change every number to the same value `y`, where `y` is a palindrome (like 121 or 7). Changing `x` to `y` costs `|x − y|`. Return the
smallest total cost.

## Background

**Without the palindrome rule,** the best `y` is the median: the total distance is smallest there.

**Moving away from the median only costs more.** The total distance goes up steadily as `y` moves further from the median, in either
direction. So the best palindrome is the closest one **below** the median, or the closest one **above** it. Try both.

**Finding them.** Palindromes are never far apart, so stepping down or up one number at a time finds them quickly. With an even
count there are two middle values; trying both is enough.

## Approaches

### 1. The total distance is smallest at the median; the cost goes up the further we move from it, so the best palindrome is the closest one below or above the median; find both by stepping outwards

**Complexity.** O(n log n) plus the distance to the nearest palindromes.

<!-- code: near_median -->

## The general form

*Make all values equal with a restricted target: start from the median and take the nearest allowed values on each side.*

- 2967 Minimum Cost to Make Array Equalindromic.
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- The median is already a palindrome.

## Related problems

- 462.
