class Solution:
    def getAverages(self, nums: List[int], k: int) -> List[int]:
        n, size = len(nums), 2 * k + 1
        res = [-1] * n
        total = 0
        for i, x in enumerate(nums):
            total += x
            if i >= size:
                total -= nums[i - size]  # drop the number that left the window
            if i >= size - 1:
                res[i - k] = total // size  # the window's centre
        return res
