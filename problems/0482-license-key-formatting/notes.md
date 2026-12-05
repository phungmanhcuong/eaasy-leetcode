## The task

Reformat a license key: remove the existing dashes, convert letters to upper case, and regroup the characters
into groups of exactly `k` separated by dashes, **except the first group**, which may be shorter (but not
empty).

## Background

**The irregular group is at the front, so work from the back.** Scanning from the right, every group is simply
"the next `k` characters"; whatever is left over at the end of the scan is the short first group. Build the
result reversed and flip it once.

The separator is inserted **before writing a character when the current group is already full**. This placement
guarantees that a dash is only written when another character really follows: no leading dash when the count is
a multiple of `k`, and no trailing dash at all. Writing the dash *after* every k-th character instead produces
the classic bug: a stray dash at the front.

**Or compute the first group's length.** After removing the dashes there are `n` characters; the first group
has `n mod k` characters, or `k` if the remainder is 0. Then cut the rest in steps of `k`.

**Details.** A key consisting only of dashes becomes the empty string. Digits are unaffected by upper-casing.
Build with a string builder or a list: repeated string concatenation is quadratic.

The pattern, *group from the right in fixed chunks*, is the same as writing thousands separators (problem 1556)
or splitting a binary number into hexadecimal digits.

## Approaches

### 1. Scan from the right, inserting a dash after every k characters, then reverse

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: build_from_the_end -->

### 2. Clean the string; the first group gets the remainder, the others k each

**Complexity.** O(n) time and space.

**Choose it when** library string functions are preferred.

<!-- code: first_group_by_remainder -->

## The general form

*Regroup or separate a sequence in fixed-size chunks counted from one end:*

- 482 License Key Formatting.
- 1556 Thousand Separator.
- 541 Reverse String II (chunks of 2k from the left).
- 68 Text Justification, 1592 Rearrange Spaces Between Words (distribute separators).
- 831 Masking Personal Information, 1694 Reformat Phone Number (grouping rules with a special last group).

## Edge cases

- Only dashes (empty result).
- A total that is a multiple of `k` (no leading dash).
- `k` larger than the number of characters (one group).
- Leading and trailing dashes in the input.

## Related problems

- 1556 Thousand Separator, 1694 Reformat Phone Number, 541 Reverse String II, 68 Text Justification.
