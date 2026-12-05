## The task

Index `i` (not the first or last) is *special* if `nums[i]` is bigger than both neighbours. You may add 1 to numbers. First get as many special
indices as possible, then use as few additions as possible. Return that number of additions.

## Background

**The most possible.** Two special indices cannot be neighbours. With `m = n − 2` candidates (indices 1 to `n − 2`), at most `⌈m/2⌉` can be special.

**Costs are independent.** Making `i` special costs `max(0, max(neighbours) + 1 − nums[i])`. Only special indices are raised, and their neighbours are
never special, so the costs do not affect each other.

**Which indices?**

- `m` odd: the only way to fit `⌈m/2⌉` is 1, 3, 5, …, `n − 2`.
- `m` even: there is exactly one spot with a gap of two. So the choice is odd indices up to some point, then even indices after it. Try every switch
  point with prefix sums of the odd costs and suffix sums of the even costs.

## Approaches

### 1. Special indices cannot touch, so the most possible is every other index; with an odd number of candidates the choice is forced (1, 3, 5, ...); with an even number, the chosen ones are odd indices up to some point and even indices after it, so try every switch point with prefix and suffix sums of the costs

**Complexity.** O(n).

<!-- code: odd_then_even -->

## The general form

*"As many as possible, then as cheap as possible" with a no-neighbours rule: the maximum fixes the pattern up to one gap.*

- 3891 Minimum Increase to Maximize Special Indices.
- 2943 Maximize Area of Square Hole in Grid.

## Edge cases

- Three numbers (one candidate).

## Related problems

- 3892.
