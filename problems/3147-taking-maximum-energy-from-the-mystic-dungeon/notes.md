## The task

Pick a starting magician `i`. You take `energy[i]`, then jump to `i + k`, take that, and so on until you jump past the end. Return the most
energy you can end with.

## Background

**Sums from the back.** Starting at `i` gives `energy[i]` plus whatever starting at `i + k` gives. Fill these from the end, then take the
best start.

## Approaches

### 1. Starting at i you collect energy[i], energy[i + k], ... to the end; compute these sums from the back with gain[i] = energy[i] + gain[i + k], and take the best start

**Complexity.** O(n).

<!-- code: jump_sums -->

## The general form

*Fixed jumps to the end: DP from the back, `value[i] = item[i] + value[i + k]`.*

- 3147 Taking Maximum Energy From the Mystic Dungeon.
- 1696 Jump Game VI.

## Edge cases

- All energies negative (the best single last stretch).

## Related problems

- 1696.
