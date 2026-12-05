## The task

Pick one digit `d1` and replace every copy of it in `num` by another digit `d2` (leading zeros are allowed in the result).
Return the largest value you can make minus the smallest value you can make (the two choices are separate).

## Background

**Largest:** the leftmost digit matters most. Find the first digit that is not 9 and turn every copy of it into 9.

**Smallest:** turn every copy of the first digit into 0. The first digit then drops to 0, which beats anything else.

## Approaches

### 1. For the largest value, turn every copy of the first digit that is not 9 into 9; for the smallest, turn every copy of the first digit into 0; return the difference

**Complexity.** O(log num).

<!-- code: remap_first -->

## The general form

*Maximise or minimise by changing one digit everywhere: act on the leftmost digit that can change.*

- 2566 Maximum Difference by Remapping a Digit.
- 1432 Max Difference You Can Get From Changing an Integer.

## Edge cases

- All digits 9.

## Related problems

- 1432.
