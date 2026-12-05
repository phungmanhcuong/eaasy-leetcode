## The task

Tax brackets `[upper, percent]` are sorted. The first `upper₀` dollars are taxed at `percent₀`, the next part up to
`upper₁` at `percent₁`, and so on. Return the total tax on `income`.

## Background

**Tax each slice.** The slice of income inside a bracket is from the previous upper bound to this one, but never above
the income. Stop once the income is used up.

**Checking.** The answer is a decimal number, compared with a small tolerance.

## Approaches

### 1. Go through the brackets in order; the income between the previous upper bound and this one (capped at the income) is taxed at this bracket's percent

**Complexity.** O(number of brackets).

<!-- code: bracket_by_bracket -->

## The general form

*Piecewise rates: walk the pieces, each taking its slice.*

- 2303 Calculate Amount Paid in Taxes.
- 2224 Minimum Number of Operations to Convert Time.

## Edge cases

- Zero income.

## Related problems

- 2224.
