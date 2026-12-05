class Solution:
    def smallestDistancePair(self, nums: List[int], k: int) -> int:
        count = [0] * (max(nums) + 1)  # count[d]: number of pairs at distance d
        for i, x in enumerate(nums):
            for y in nums[i + 1:]:
                count[abs(x - y)] += 1
        for d, c in enumerate(count):
            k -= c
            if k <= 0:
                return d
        return -1
