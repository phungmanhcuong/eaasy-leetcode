class Solution:
    def minCost(self, nums: List[int], cost: List[int]) -> int:
        pairs = sorted(zip(nums, cost))
        half, passed = sum(cost), 0
        target = pairs[0][0]
        for x, c in pairs:
            passed += c
            if 2 * passed >= half:  # the weighted median
                target = x
                break
        return sum(abs(x - target) * c for x, c in pairs)
