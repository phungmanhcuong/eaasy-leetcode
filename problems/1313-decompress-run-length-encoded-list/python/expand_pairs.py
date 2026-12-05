class Solution:
    def decompressRLElist(self, nums: List[int]) -> List[int]:
        out = []
        for i in range(0, len(nums), 2):
            out += [nums[i + 1]] * nums[i]  # nums[i] copies of nums[i + 1]
        return out
