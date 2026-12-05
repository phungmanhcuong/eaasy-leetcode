## The task

Cut the string into the fewest parts so that no letter repeats inside a part.

## Background

**Make each part as long as possible.** Keep extending the current part; cut only when the next letter is already in it.
Cutting later never makes things worse for the rest, so this greedy is best.

## Approaches

### 1. Walk the string, keeping the letters of the current part; when a letter repeats, start a new part there

**Complexity.** O(n).

<!-- code: cut_on_repeat -->

## The general form

*Fewest pieces with a "no repeat" rule: extend each piece as far as possible.*

- 2405 Optimal Partition of String.
- 763 Partition Labels.

## Edge cases

- All letters the same.

## Related problems

- 763.
