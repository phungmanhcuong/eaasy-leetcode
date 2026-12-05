## The task

Reverse the letters among the letter positions, and reverse the special characters among the special-character positions. Return the result.

## Background

**Two lists.** Put the letters in one list and the special characters in another. Walk through the string; at a letter position take the last unused
letter, at a special position take the last unused special character.

## Approaches

### 1. Collect the letters and the special characters separately, then refill each kind's positions from the end of its own list

**Complexity.** O(n).

<!-- code: reverse_each_kind -->

## The general form

*Reverse only some positions: list those values, then write them back in reverse.*

- 3823 Reverse Letters Then Special Characters in a String.
- 917 Reverse Only Letters.

## Edge cases

- Only one kind of character.

## Related problems

- 917.
