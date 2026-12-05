class Solution:
    def stoneGameV(self, stoneValue: List[int]) -> int:
        n = len(stoneValue)
        prefix = [0, *accumulate(stoneValue)]
        best = [[0] * n for _ in range(n)]  # best[i][j]: Alice's best score from stones i..j
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                value = 0
                for k in range(i, j):  # split into i..k and k+1..j
                    left = prefix[k + 1] - prefix[i]
                    right = prefix[j + 1] - prefix[k + 1]
                    if left < right:
                        value = max(value, left + best[i][k])  # Bob throws away the heavier right part
                    elif left > right:
                        value = max(value, right + best[k + 1][j])
                    else:  # a tie: Alice chooses which part to keep
                        value = max(value, left + max(best[i][k], best[k + 1][j]))
                best[i][j] = value
        return best[0][n - 1]
