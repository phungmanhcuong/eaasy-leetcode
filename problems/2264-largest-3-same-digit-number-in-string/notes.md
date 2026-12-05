## The task

Return the largest 3-character substring made of one repeated digit (like `"777"`), or `""` if there is none.

## Background

**Check every window of 3.** Among the windows that hold one digit three times, keep the largest digit.

## Approaches

### 1. Look at every window of 3 characters; keep the largest digit that fills a whole window

**Complexity.** O(n).

<!-- code: three_in_a_row -->

## The general form

*Fixed-length windows: check each one.*

- 2264 Largest 3-Same-Digit Number in String.
- 1446 Consecutive Characters.

## Edge cases

- `"000"` is a valid answer.

## Related problems

- 1446.
