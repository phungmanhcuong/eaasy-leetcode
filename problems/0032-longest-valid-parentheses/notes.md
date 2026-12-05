## The task

A string holds only `(` and `)`. Return the length of the longest contiguous part that is a well-formed bracket
string.

## Background

Problem 20 asked "is the whole string valid?". Asking for the **longest valid part** needs positions, not only a
yes or no, and there are three classic ways to get them. Each is a reusable technique:

1. **Stack of indices.** Push positions instead of characters. After matching, what remains on the stack are the
   positions that could *not* be matched; valid stretches are the gaps between them.
2. **Counters in both directions.** With one bracket type, a stack is only a counter (see problem 20). A counter
   scan from the left finds every valid stretch that is not followed by surplus openers; a scan from the right
   finds the rest.
3. **Dynamic programming on "ends at i".** Many "longest contiguous …" problems are solved by defining the answer
   for parts that end exactly at each index and extending by one character.

## Approaches

### 1. Stack of indices

Keep on the stack the index of the last unmatched position (start with −1, "just before the string") and above it
the indices of open brackets. For `)`: pop. If the stack is now empty, this closer was unmatched and becomes the
new boundary. Otherwise the valid stretch reaches from just after the new top to here: `i − top`.

**Why `i − top` is right.** After the pop, the top is the nearest position to the left that is not part of a
matched pair; everything between it and `i` has been matched.

**Complexity.** Time O(n), space O(n).

**Choose it when** asked this question: one pass, and the invariant is easy to state.

<!-- code: stack_indices -->

### 2. Two passes with counters

Left to right: count openers and closers. Equal counts mean a valid stretch since the last reset; more closers
than openers means a broken point: reset both. This misses stretches like `(()` where openers stay ahead for
ever, so run the mirror scan from the right with the roles swapped and take the maximum.

**Why two passes are enough.** Take a longest valid stretch. In the left-to-right scan the counters are equal at
its right end unless the scan entered it with surplus openers that are never closed; in that case the
right-to-left scan enters it from the other side with no surplus, because a surplus on *both* sides would let the
stretch be extended.

**Complexity.** Time O(n), space O(1).

**Choose it when** O(1) memory is asked for.

<!-- code: two_counters -->

### 3. Longest valid part ending at each index

`len[i]` is the length of the longest valid part ending at `i` (0 if `s[i]` is `(`). For a `)` at `i`, skip back
over the valid part ending at `i − 1`; the character just before it, at `partner = i − len[i−1] − 1`, must be `(`.
Then

```text
len[i] = len[i-1] + 2 + len[partner-1]
          inner     pair  what was already valid before the partner
```

The last term joins neighbours such as `()` + `(())`.

**Complexity.** Time O(n), space O(n).

**Choose it when** you want the DP formulation, or the per-index values themselves are needed.

<!-- code: dp -->

## The general form

*Longest valid contiguous part under a matching rule:* reduce to "which positions cannot be matched", then take
the longest gap. The same three techniques appear in:

- 1249 Minimum Remove to Make Valid Parentheses: the unmatched indices are what to delete.
- 921 Minimum Add to Make Parentheses Valid: count the unmatched ones.
- 678 Valid Parenthesis String (with `*`): the counter becomes a range of possible depths.
- 53 Maximum Subarray, 300 Longest Increasing Subsequence: "best … ending at i" as the DP state.

## Edge cases

- Empty string; only openers; only closers.
- Valid parts next to each other must be joined (`()(())`).
- An unmatched opener between two valid parts keeps them apart (`()(()`).
- Surplus openers in front (`(()`): the reason for the second pass in approach 2.

## Related problems

- 20 Valid Parentheses, 22 Generate Parentheses, 301 Remove Invalid Parentheses, 921, 1249.
