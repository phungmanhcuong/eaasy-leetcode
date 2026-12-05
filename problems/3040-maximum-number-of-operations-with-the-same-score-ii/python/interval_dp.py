class Solution:
    def maxOperations(self, nums: List[int]) -> int:
        n = len(nums)
        best = 0
        for score in {nums[0] + nums[1], nums[-2] + nums[-1], nums[0] + nums[-1]}:  # first move options
            most = [[0] * (n + 1) for _ in range(n + 1)]  # most[l][r]: operations on nums[l..r-1]
            for length in range(2, n + 1):
                for l in range(n - length + 1):
                    r = l + length
                    v = 0
                    if nums[l] + nums[l + 1] == score:
                        v = max(v, 1 + most[l + 2][r])  # the first two
                    if nums[r - 2] + nums[r - 1] == score:
                        v = max(v, 1 + most[l][r - 2])  # the last two
                    if nums[l] + nums[r - 1] == score:
                        v = max(v, 1 + most[l + 1][r - 1])  # the first and the last
                    most[l][r] = v
            best = max(best, most[0][n])
        return best
