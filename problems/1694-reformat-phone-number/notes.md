## The task

Format a phone number: drop spaces and dashes, then group the digits into blocks of 3 from the left, joined by
dashes. The end is special: 4 leftover digits become two blocks of 2; 2 or 3 leftover digits form one block.

## Background

**Follow the rules directly.** Take blocks of 3 while more than 4 digits remain; then handle the 2, 3 or 4
digits left.

## Approaches

### 1. Keep only the digits; take blocks of 3 while more than 4 digits remain; finish with 2 + 2 for four digits, or one block of 2 or 3

**Complexity.** O(n).

<!-- code: groups_of_three -->

## The general form

*Group items into blocks with a special rule at the end.*

- 1694 Reformat Phone Number.
- 1556 Thousand Separator.

## Edge cases

- Exactly 2, 3 or 4 digits.
- Spaces and dashes everywhere.

## Related problems

- 1556.
