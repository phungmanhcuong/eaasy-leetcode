class Solution:
    def minSwaps(self, nums: List[int]) -> int:
        n, ones = len(nums), sum(nums)
        zeros_in = ones - sum(nums[:ones])  # zeros inside the current window of length `ones`
        best = zeros_in
        for start in range(1, n):  # the window wraps around the end
            zeros_in += (1 - nums[(start + ones - 1) % n]) - (1 - nums[start - 1])
            best = min(best, zeros_in)
        return best  # each zero in the block swaps with a one outside it
