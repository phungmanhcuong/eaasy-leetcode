class Solution:
    def countQuadruplets(self, nums: List[int]) -> int:
        n = len(nums)
        pairs = [0] * n  # pairs[j]: (i, k) so far with i < j < k and nums[i] < nums[k] < nums[j]
        total = 0
        for k in range(n):  # the newest index, playing either "k" or "l"
            less = 0  # earlier indexes (before j) with a value below nums[k]
            for j in range(k):
                if nums[j] < nums[k]:
                    less += 1
                    total += pairs[j]  # k is the l for all of j's pairs
                else:
                    pairs[j] += less  # k is a new k for j, with each smaller i before j
        return total
