class Solution:
    def countGoodRotations(self, nums: List[int]) -> int:
        n, half = len(nums), len(nums) // 2
        total = sum(nums)
        window = sum(nums[:half])  # first half of the rotation starting at 0
        good = 0
        for r in range(n):
            if 2 * window > total:
                good += 1  # first half beats the second half
            window += nums[(r + half) % n] - nums[r]  # move the window one step around the circle
        return good
