class Solution:
    def maximumSubarrayXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        score = [[0] * n for _ in range(n)]  # score of nums[i..j]
        best = [[0] * n for _ in range(n)]  # best score of any subarray inside nums[i..j]
        for i in range(n - 1, -1, -1):
            score[i][i] = best[i][i] = nums[i]
            for j in range(i + 1, n):
                score[i][j] = score[i][j - 1] ^ score[i + 1][j]
                best[i][j] = max(score[i][j], best[i][j - 1], best[i + 1][j])
        return [best[l][r] for l, r in queries]
