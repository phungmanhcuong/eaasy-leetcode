class Solution:
    def threeSumClosest(self, nums: List[int], target: int) -> int:
        return min((a + b + c for a, b, c in combinations(nums, 3)), key=lambda total: abs(total - target))
