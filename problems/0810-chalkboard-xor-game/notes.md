## The task

Numbers are written on a board. Alice and Bob alternately erase one number, Alice first. A player who makes the
XOR of the remaining numbers **0** by erasing **loses**; a player who starts a turn with the XOR already 0
**wins**. Decide whether Alice wins with optimal play.

## Background

A game whose full search is exponential and whose answer is one line. The reasoning is the content.

**Claim.** Alice wins **iff** the XOR of all numbers is 0, **or** the count of numbers is **even**.

**Case 1: XOR = 0 at the start.** Alice wins by the rules.

**Case 2: XOR = S ≠ 0 and `n` is even.** Alice needs a *safe* move: a number `x` whose removal leaves a
non-zero XOR, i.e. `S ^ x ≠ 0`, i.e. `x ≠ S`. Suppose no safe move existed: every number would equal `S`. But
the XOR of an **even** number of copies of `S` is 0, contradicting `S ≠ 0`. So Alice always has a safe move.
After it, Bob faces an **odd** count with non-zero XOR…

**Case 3: XOR ≠ 0 and `n` is odd.** Whatever the player to move does, either the move makes the XOR 0 (and the
mover loses immediately), or it leaves an even count with non-zero XOR, which by Case 2 is a position where the
opponent always has a safe move; this continues until the odd-count player is left with a single number and
must erase it (XOR of nothing is 0): a loss.

So with `XOR ≠ 0` the parity of the count decides: even → the player to move wins, odd → loses.

**The shape of the argument.** *"The player in the good position always has a move that keeps the position
good, and the game must end badly for the other side."* An invariant plus a counting contradiction: the same
style as Nim (292, XOR of piles), 1025 (divisor game: parity), 877 (stone game: the first player can always
take all even or all odd piles).

**Verification by search.** For small inputs a memoised minimax over subsets (bitmask of remaining numbers)
confirms the claim; it is included as the reference.

## Approaches

### 1. Alice wins exactly when the XOR is already 0 or the count of numbers is even

**Complexity.** O(n) time, O(1) space.

**Choose it when** you can give the proof.

<!-- code: xor_and_parity -->

### 2. Game search over subsets (reference for small inputs)

**Complexity.** O(2ⁿ · n) (marked slow). In Java the mask is an int, so it only works for n ≤ 30; with more numbers `1 << n` wraps around and the answer is wrong.

**Choose it when** checking a conjecture on small cases.

<!-- code: memo_minimax -->

## The general form

See [problem 789](../0789-escape-the-ghosts/README.md): games decided by an invariant.

- 810 Chalkboard XOR Game (XOR and parity of the count).
- 292 Nim Game (n mod 4), 1025 Divisor Game (parity of n).
- 877 Stone Game (first player always wins), 1406 Stone Game III (when DP is really needed).
- 464 Can I Win, 294 Flip Game II (search over states with a memo).
- 1908 Game of Nim (XOR of the piles).

## Edge cases

- The XOR is 0 before the first move (Alice wins even with an odd count).
- A single non-zero number (Alice must erase it and loses).
- All numbers equal: even count → XOR 0 → Alice wins; odd count → Alice loses.

## Related problems

- 292 Nim Game, 1025 Divisor Game, 877 Stone Game, 464 Can I Win.
