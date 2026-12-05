class Solution:
    def majorityElement(self, nums: List[int]) -> List[int]:
        return [x for x, c in Counter(nums).items() if c > len(nums) // 3]
