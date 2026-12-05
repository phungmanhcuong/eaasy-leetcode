class Solution:
    def findPermutation(self, nums: List[int]) -> List[int]:
        n = len(nums)
        full = (1 << n) - 1

        @cache
        def cost(mask: int, last: int) -> int:
            """Cheapest cost to place the numbers not in mask, given that `last` was placed most recently."""
            if mask == full:
                return abs(last - nums[0])  # close the cycle back to the first number (0)
            return min(abs(last - nums[nxt]) + cost(mask | 1 << nxt, nxt)
                       for nxt in range(n) if not mask >> nxt & 1)

        res, mask, last = [0], 1, 0  # 0 goes first
        for _ in range(n - 1):
            target = cost(mask, last)
            for nxt in range(n):  # the smallest next number that keeps the best cost
                if not mask >> nxt & 1 and abs(last - nums[nxt]) + cost(mask | 1 << nxt, nxt) == target:
                    res.append(nxt)
                    mask |= 1 << nxt
                    last = nxt
                    break
        return res
