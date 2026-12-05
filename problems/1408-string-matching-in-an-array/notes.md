## The task

Return every word that appears **inside** another word of the list (as a substring). Any order.

## Background

**Small input: check every pair.** For each word, test whether any other word contains it. With at most 100
words of length 30, this is tiny.

**A faster trick:** join all words with a separator (for example `"mass,as,hero,superhero"`); a word is a
substring of another word exactly when it occurs at least twice in the joined string.

## Approaches

### 1. Keep a word if it appears inside some other word

**Complexity.** O(n² · L²) worst case, small here.

<!-- code: check_all_pairs -->

## The general form

*Substring relations between words.*

- 1408 String Matching in an Array.
- 1455 Check If a Word Occurs As a Prefix of Any Word in a Sentence.

## Edge cases

- No matches.
- Chains (`a` in `ab` in `abc`).

## Related problems

- 1455.
