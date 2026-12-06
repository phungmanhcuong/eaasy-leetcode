## The task

Repeatedly delete a block of at least two neighbouring numbers; it costs the sum of the block's first and last numbers. Return the cheapest way to delete
everything.

## Background

**Only block ends cost anything.** Everything strictly inside a block disappears for free. Each number is deleted once, so each number is an end at most
once, and each block has exactly two ends.

**Which numbers must be ends?** The first number of the array never has anything to its left, so it can never be strictly inside a block: it must be an
end. The same holds for the last number.

**Any even number of other ends is possible.** Pick the extra ends in position order and pair them up neighbour by neighbour; delete those inner blocks
first, then one block from the first to the last number. So the cost is `nums[0] + nums[n − 1]` plus an even number of middle numbers of our choice:
take the smallest ones in pairs while a pair's sum is still negative.

## Approaches

### 1. Only the two ends of each deleted block cost anything, the first and last numbers must be ends of some block, and any even number of other numbers can be ends too (delete inner blocks first); so pay the first and last numbers, then add the smallest middle numbers in pairs while a pair still lowers the total

**Complexity.** O(n log n).

<!-- code: pay_for_endpoints -->

## The general form

*Costs that only depend on the ends of each removed block: find which elements must be ends, then choose the rest freely.*

- 4123 Minimum Cost to Delete Array.
- 1547 Minimum Cost to Cut a Stick.

## Edge cases

- Two numbers (one block).
- One negative middle number alone (it cannot be used without a partner).

## Related problems

- 1547.
