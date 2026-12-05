## The task

On an old phone keypad, pressing a key 1, 2 or 3 times (4 times for keys 7 and 9) types one letter. Given the key presses
(without the pauses between letters), count how many messages they could mean, modulo 10⁹ + 7.

## Background

**This is "ways to cut a string", like [problem 91](../0091-decode-ways/README.md).** The last letter of the message used
the last `j` presses, where those presses are all the same key and `j` is at most 3 (or 4). So:

```text
ways[i] = ways[i - 1] + ways[i - 2] + ways[i - 3] (+ ways[i - 4] for keys 7 and 9),
          counting only the lengths whose presses are all the same key
```

## Approaches

### 1. ways[i] = the number of messages for the first i key presses; the last letter used 1, 2, 3 (or 4 for keys 7 and 9) equal presses, so add ways[i - j] for each length j that fits

**Complexity.** O(n).

<!-- code: ways_dp -->

## The general form

See [problem 91](../0091-decode-ways/README.md): count ways to cut a string into valid pieces with DP over the last piece.

- 2266 Count Number of Texts.
- 91 Decode Ways.

## Edge cases

- Keys 7 and 9 (four letters).
- A long run of one key.

## Related problems

- 91.
