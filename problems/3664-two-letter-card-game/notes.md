## The task

Each card has two letters. Two cards are *compatible* if both contain the letter `x` and they differ in exactly one position. Each turn removes a
compatible pair and scores 1. Return the most points.

## Background

**Three kinds of useful cards.** `x?` (x first), `?x` (x second) and `xx`.

- Two `x?` cards pair when their other letters differ (same for `?x`).
- An `xx` card pairs with any `x?` or `?x` card. Two `xx` cards are identical, so they never pair.
- `x?` and `?x` cards never pair (they differ in both positions, or not at all).

**Inside one side.** With cards grouped by their other letter, the most pairs is `min(total / 2, total − largest group)`. If `s` double cards join
this side, each should take a card from the currently largest group (that makes the rest easier to pair). Pairing a card with a double is never
worse than leaving it for an inside pair.

**Share the doubles.** Try every split of the `xx` cards between the two sides and keep the best total.

## Approaches

### 1. Only cards with x matter: 'x?' cards, '?x' cards and 'xx' cards; two 'x?' cards pair if their other letters differ, and an 'xx' card pairs with any 'x?' or '?x'; for each way to share the 'xx' cards between the two sides, each side matches as many of its cards as possible with them (taking from its most common letter) and pairs the rest among themselves

**Complexity.** O(n log n).

<!-- code: split_the_doubles -->

## The general form

*Most pairs among groups where same-group items cannot pair: `min(total / 2, total − largest group)`; extra "pair with anyone" items take from the
largest group first.*

- 3664 Two-Letter Card Game.
- 1953 Maximum Number of Weeks for Which You Can Work.

## Edge cases

- No card contains `x` (0).
- Only `xx` cards (0).

## Related problems

- 1953.
