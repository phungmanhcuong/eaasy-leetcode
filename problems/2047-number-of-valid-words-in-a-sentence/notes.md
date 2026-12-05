## The task

Count the valid words in a sentence. A token is valid if it has no digits, at most one hyphen (with a letter on both
sides), and at most one punctuation mark (`!`, `.`, `,`) which must be at the very end.

## Background

**Split on spaces** (there can be several in a row) and check each token against the three rules.

## Approaches

### 1. Split by spaces; a token is a word if it has no digits, at most one hyphen with letters on both sides, and at most one punctuation mark at the very end

**Complexity.** O(n).

<!-- code: token_rules -->

## The general form

*Validate tokens against simple rules: split, then check each rule.*

- 2047 Number of Valid Words in a Sentence.
- 1410 HTML Entity Parser.

## Edge cases

- Several spaces in a row.
- A hyphen at the start or end.

## Related problems

- 1410.
