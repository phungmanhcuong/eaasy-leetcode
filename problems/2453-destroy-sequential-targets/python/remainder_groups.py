class Solution:
    def destroyTargets(self, nums: List[int], space: int) -> int:
        count = Counter(x % space for x in nums)  # remainder -> how many targets
        return min(nums, key=lambda x: (-count[x % space], x))  # biggest group first, then the smallest seed
