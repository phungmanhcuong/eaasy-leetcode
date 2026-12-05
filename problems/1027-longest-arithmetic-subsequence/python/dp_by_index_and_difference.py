class Solution:
    def longestArithSeqLength(self, nums: List[int]) -> int:
        best = 2
        length = [{} for _ in nums]  # length[i][d]: longest arithmetic subsequence ending at i with difference d
        for i, x in enumerate(nums):
            for j in range(i):
                d = x - nums[j]
                cur = length[j].get(d, 1) + 1  # extend the chain ending at j, or start a pair
                if cur > length[i].get(d, 0):
                    length[i][d] = cur
                    if cur > best:
                        best = cur
        return best
