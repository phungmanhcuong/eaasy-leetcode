## The task

Some indices hold a token. Each token may stay or move one place to the left (once). A covered index is one with a token at the end. Return the largest
sum of `nums` over the covered indices.

## Background

**Only neighbours interact.** A token at `i` covers `i` or `i − 1`. Two tokens can only clash when one at `i` steps onto `i − 1`, where another token
may already be staying.

**Two running totals.** Going left to right, keep the best total where index `i` is covered by its own token (`held`), and where it is not (`open`).

- Token at `i` stays: `held = max(open, held) + nums[i]`.
- Token at `i` steps left: it adds `nums[i − 1]` only if `i − 1` was not covered already: `open = max(open + nums[i − 1], held)`.
- No token at `i`: `open = max(open, held)`.

## Approaches

### 1. Each token either stays or steps one place left; go left to right keeping two best totals: index i covered by its own token, or not; a token that steps left adds nums[i - 1] only if that index is not covered yet

**Complexity.** O(n).

<!-- code: stay_or_step_left -->

## The general form

*Each item picks one of two neighbouring spots: a DP over positions that remembers whether the last spot is taken.*

- 3952 Maximum Total Value of Covered Indices.
- 198 House Robber.

## Edge cases

- A token at index 0 (it cannot move).
- No tokens (0).

## Related problems

- 198.
