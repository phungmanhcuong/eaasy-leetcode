## The task

A message is spam if at least two of its words are banned (the same word twice counts). Is it spam?

## Background

**A set of banned words.** Count the message words found in it.

## Approaches

### 1. Put the banned words in a set and count how many message words are in it; it is spam at two

**Complexity.** O(n + m).

<!-- code: count_banned -->

## The general form

*"Is it in the list?": a set.*

- 3295 Report Spam Message.
- 819 Most Common Word.

## Edge cases

- One banned word used twice (spam).

## Related problems

- 819.
