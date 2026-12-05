## The task

Repeatedly delete **two adjacent equal letters** from a string until no such pair exists. Return the final
string (it is unique).

## Background

**Removals cascade: use a stack.** Deleting a pair can bring two equal letters together (`abba → aa → ""`).
Rescanning after every deletion is O(n²). A stack handles the cascade in one pass: the stack holds the
string reduced so far; each new character either cancels with the top (pop) or is appended (push). After a
pop, the new top is exactly the letter that has become adjacent to the next input character.

**The result string is the stack.** A `StringBuilder` / list of characters serves as both.

**In-place variant.** With a character array, a write index plays the stack pointer: `i` for the top, moving
back on a cancellation: O(1) extra space.

**Order does not matter.** Whichever pair is removed first, the final string is the same (the reduction is
confluent), which is why a left-to-right greedy is legitimate.

**The cancellation family.** 20 (brackets), 1209 (k equal adjacent letters: stack of (char, count)), 1544
(make the string great: opposite cases cancel), 2390 (stars), 735 (asteroids), 1003 (`abc`).

## Approaches

### 1. Use the result as a stack: a character equal to the top removes it, any other character is pushed

**Complexity.** O(n) time, O(n) space.

<!-- code: stack -->

## The general form

See [problem 1003](../1003-check-if-word-is-valid-after-substitutions/README.md): reduce a string by
cancelling a local pattern.

- 1047 Remove All Adjacent Duplicates In String (pairs).
- 1209 Remove All Adjacent Duplicates in String II (runs of k).
- 1544 Make The String Great, 2390 Removing Stars From a String.
- 20 Valid Parentheses, 735 Asteroid Collision.

## Edge cases

- Everything cancels (empty result).
- Odd runs (`aaa` → `a`).
- Cascading removals across earlier letters.

## Related problems

- 1209, 1544, 20 Valid Parentheses.
