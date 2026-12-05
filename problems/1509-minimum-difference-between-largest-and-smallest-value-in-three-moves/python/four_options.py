class Solution:
    def minDifference(self, nums: List[int]) -> int:
        if len(nums) <= 4:
            return 0  # change up to 3 numbers to equal the remaining one
        a = sorted(nums)
        # remove `low` numbers from the bottom and 3 - low from the top
        return min(a[len(a) - 1 - (3 - low)] - a[low] for low in range(4))
