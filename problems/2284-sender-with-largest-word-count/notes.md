## The task

Each message has a sender. Return the sender who sent the most words in total. On a tie, return the name that is largest
in dictionary order (uppercase letters come before lowercase ones).

## Background

**Add up words per sender,** then pick the best by (word count, name).

## Approaches

### 1. Add up the words of each sender (spaces + 1 per message); pick the sender with the most words, and the alphabetically largest name on a tie

**Complexity.** O(total length).

<!-- code: words_per_sender -->

## The general form

*Totals per key, then the best key by a pair of rules.*

- 2284 Sender With Largest Word Count.
- 819 Most Common Word.

## Edge cases

- Ties between names that differ in case.

## Related problems

- 819.
