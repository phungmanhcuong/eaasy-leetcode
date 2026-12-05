## The task

A query *matches* the pattern if **lowercase** letters can be inserted into the pattern to obtain the query.
For each query return whether it matches.

## Background

**Restated:** the pattern must be a **subsequence** of the query, and every query character that is *not*
part of the match must be **lowercase**.

**Two pointers.** Walk the query with a pointer `p` into the pattern:

- the character equals `pattern[p]` → consume it (`p += 1`);
- otherwise it is an inserted character → it must be lowercase, else fail.

At the end the whole pattern must have been consumed.

**Why matching greedily is right.** Uppercase letters can never be skipped, so they are matched exactly
where they stand; for a lowercase pattern letter, taking the earliest occurrence leaves the most room for
the rest (the standard subsequence argument, 392).

**Equivalent regular expression.** Join the pattern's characters with `[a-z]*` (also at both ends) and
require a full match: `F[a-z]*B[a-z]*` for `"FB"`.

**Related subsequence checks.** 392 (is subsequence), 524 (longest word through deleting), 792 (number of
matching subsequences), 925 (long pressed name: a different insertion rule), 1055.

## Approaches

### 1. Walk the query: a character equal to the next pattern character consumes it; any other character must be lowercase

**Complexity.** O(total length of the queries) time.

<!-- code: two_pointers -->

## The general form

*Subsequence matching with a restriction on the skipped characters:*

- 1023 Camelcase Matching (skipped characters must be lowercase).
- 392 Is Subsequence (no restriction).
- 925 Long Pressed Name (skipped characters must repeat the previous one).
- 844 Backspace String Compare, 2486 Append Characters to String to Make Subsequence.

## Edge cases

- An uppercase letter in the query that the pattern does not contain.
- The pattern not completely matched.
- Pattern with lowercase letters (they must appear in order).
- Query equal to the pattern.

## Related problems

- 392 Is Subsequence, 925 Long Pressed Name, 792.
