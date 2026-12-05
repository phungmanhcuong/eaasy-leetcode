## The task

Same as [problem 2932](../2932-maximum-strong-pair-xor-i/README.md), but with up to 5 · 10⁴ numbers: return the largest
`x XOR y` over pairs with `|x − y| ≤ min(x, y)`.

## Background

**Simplify the rule.** If `x ≤ y`, the rule says `y − x ≤ x`, that is `y ≤ 2x`.

**Sort and slide.** Go through the numbers from small to large, treating each one as `y`. Its partners are the numbers `x ≤ y` with
`2x ≥ y`. As `y` grows, small numbers drop out for good, so the partners form a sliding window.

**Best XOR in the window.** Keep the window's numbers in a *binary trie* (a tree over the bits, highest bit first). To get the best
XOR with `y`, walk down and choose the opposite bit whenever possible. Counts on the trie nodes let us remove numbers that leave
the window.

## Approaches

### 1. For x <= y the pair is strong when y <= 2x; sort, and for each y keep a window of the x values with 2x >= y in a binary trie (with counts so we can remove); ask the trie for the best XOR with y

**Complexity.** O(n log V).

<!-- code: window_trie -->

## The general form

*Best XOR with a condition on the partner: a binary trie over the allowed partners, with counts to support removal.*

- 2935 Maximum Strong Pair XOR II.
- 421 Maximum XOR of Two Numbers in an Array.

## Edge cases

- No strong pair except a number with itself (XOR 0).

## Related problems

- 2932, 421.
