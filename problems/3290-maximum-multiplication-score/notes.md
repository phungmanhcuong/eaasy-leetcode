## The task

Choose indexes `i₀ < i₁ < i₂ < i₃` in `b` and maximise `a[0]·b[i₀] + a[1]·b[i₁] + a[2]·b[i₂] + a[3]·b[i₃]`.

## Background

**Four stages.** `best[j]` is the top score after the first `j` numbers of `a` have been matched. Each `b[i]` may become the next match for any
stage. Going from stage 4 down to stage 1 makes sure each `b[i]` is used at most once.

## Approaches

### 1. best[j] = top score after matching the first j numbers of a to chosen indexes of b; for each b[i], from the last stage down, best[j] = max(best[j], best[j - 1] + a[j - 1] * b[i])

**Complexity.** O(4n).

<!-- code: four_stages -->

## The general form

*Pick a fixed number of items in order: DP with one state per "how many picked".*

- 3290 Maximum Multiplication Score.
- 1458 Max Dot Product of Two Subsequences.

## Edge cases

- All products negative.

## Related problems

- 1458.
