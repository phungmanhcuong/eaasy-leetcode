class Solution:
    def minSpaceWastedKResizing(self, nums: List[int], k: int) -> int:
        n = len(nums)
        waste = [[0] * n for _ in range(n)]  # one size for times i..j (the largest), minus what is used
        for i in range(n):
            top = total = 0
            for j in range(i, n):
                top = max(top, nums[j])
                total += nums[j]
                waste[i][j] = top * (j - i + 1) - total
        best = [[inf] * (k + 2) for _ in range(n + 1)]  # best[i][b]: times 0..i-1 split into b blocks
        best[0][0] = 0
        for i in range(1, n + 1):
            for b in range(1, k + 2):
                best[i][b] = min((best[start][b - 1] + waste[start][i - 1] for start in range(b - 1, i)), default=inf)
        return min(best[n][b] for b in range(1, k + 2))  # using fewer resizes is allowed
