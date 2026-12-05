class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        count = Counter()
        for x in nums:
            count[x] += 1
            if count[x] > len(nums) // 2:
                return x
