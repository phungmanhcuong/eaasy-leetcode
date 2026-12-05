class Solution:
    def stoneGameVII(self, stones: List[int]) -> int:
        n = len(stones)
        prefix = [0, *accumulate(stones)]
        best = [[0] * n for _ in range(n)]  # best[i][j]: (mover's score) - (other's score) on stones i..j
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                take_left = (prefix[j + 1] - prefix[i + 1]) - best[i + 1][j]  # remove stone i, score i+1..j
                take_right = (prefix[j] - prefix[i]) - best[i][j - 1]  # remove stone j, score i..j-1
                best[i][j] = max(take_left, take_right)
        return best[0][n - 1]
