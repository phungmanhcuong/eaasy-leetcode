class Solution:
    def longestArithSeqLength(self, nums: List[int]) -> int:
        n = len(nums)
        best = 2
        length = [[2] * n for _ in range(n)]  # length[j][k]: longest progression ending with indices j < k
        last_index = {}  # value -> latest index before j holding it
        for j in range(n):
            for k in range(j + 1, n):
                i = last_index.get(2 * nums[j] - nums[k])  # the value that must precede nums[j]
                if i is not None:
                    length[j][k] = length[i][j] + 1
                    if length[j][k] > best:
                        best = length[j][k]
            last_index[nums[j]] = j  # now available as a predecessor of later middles
        return best
