class Solution:
    def firstUniqueEven(self, nums: List[int]) -> int:
        count = Counter(nums)
        return next((x for x in nums if x % 2 == 0 and count[x] == 1), -1)
