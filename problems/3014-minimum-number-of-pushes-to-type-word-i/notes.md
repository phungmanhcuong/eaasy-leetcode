## The task

A phone has 8 keys (2 to 9). You decide which letters go on which key; the `j`-th letter on a key needs `j` presses. All letters of
`word` are different. Return the fewest presses to type `word`.

## Background

**Fill the keys in rounds.** 8 letters can cost 1 press each, the next 8 cost 2, and so on. Each letter appears once, so the order does
not matter.

## Approaches

### 1. All letters are different, so put 8 of them on the first press of the 8 keys, the next 8 on the second press, and so on; letter i costs i / 8 + 1 presses

**Complexity.** O(n).

<!-- code: eight_per_round -->

## The general form

*Cheap slots go to the most used items (here every item is used once).*

- 3014 Minimum Number of Pushes to Type Word I.
- 3016 Minimum Number of Pushes to Type Word II.

## Edge cases

- More than 8 letters.

## Related problems

- 3016.
