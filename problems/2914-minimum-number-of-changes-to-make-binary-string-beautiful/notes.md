## The task

A binary string of even length is *beautiful* if it can be cut into pieces of even length, each made of one repeated character.
Return the fewest characters to change to make `s` beautiful.

## Background

**Pieces of length 2 are enough.** Any even-length piece like `0000` is just several `00` pieces. So the string is beautiful
exactly when every pair `(0, 1), (2, 3), …` has two equal characters. Each mixed pair needs one change.

## Approaches

### 1. A beautiful string can always be cut into pieces of length 2; so look at the pairs (0,1), (2,3), ...; every pair with two different characters needs one change

**Complexity.** O(n).

<!-- code: check_pairs -->

## The general form

*Rules about "even-length blocks": they break down into blocks of length 2.*

- 2914 Minimum Number of Changes to Make Binary String Beautiful.
- 1758 Minimum Changes To Make Alternating Binary String.

## Edge cases

- Already beautiful (0).

## Related problems

- 1758.
