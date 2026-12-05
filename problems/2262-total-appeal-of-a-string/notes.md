## The task

The *appeal* of a string is the number of different letters in it. Return the sum of the appeals of all substrings.

## Background

**Count per letter, not per substring.** Each different letter in a substring adds 1. Give that point to the letter's
**first** copy in the substring.

**When is the copy at `i` the first one?** When the substring starts after the previous copy of the same letter (at
`last`) and ends at or after `i`. That is `(i − last)` possible starts times `(n − i)` possible ends.

## Approaches

### 1. Give each letter's appeal point to its first copy inside a substring; the letter at i is the first copy in every substring that starts after its previous copy and ends at or after i: (i - last) * (n - i) substrings

**Complexity.** O(n).

<!-- code: first_occurrence_counts -->

## The general form

See [problem 828](../0828-count-unique-characters-of-all-substrings-of-a-given-string/README.md): sums over all
substrings, counted by how many substrings each position is responsible for.

- 2262 Total Appeal of A String.
- 828 Count Unique Characters of All Substrings of a Given String.
- 2063 Vowels of All Substrings.

## Edge cases

- Repeated letters.
- Large totals (64 bits).

## Related problems

- 828, 2063.
