class Solution:
    def incremovableSubarrayCount(self, nums: List[int]) -> int:
        n = len(nums)
        count = 0
        for i in range(n):
            for j in range(i, n):  # remove nums[i..j]
                rest = nums[:i] + nums[j + 1:]
                if all(a < b for a, b in zip(rest, rest[1:])):  # what is left must go strictly up
                    count += 1
        return count
