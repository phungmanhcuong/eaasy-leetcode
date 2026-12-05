class Solution:
    def maxSumAfterPartitioning(self, arr: List[int], k: int) -> int:
        n = len(arr)
        best = [0] * (n + 1)  # best[i]: largest sum obtainable from the first i elements
        for i in range(1, n + 1):
            block_max = 0
            for length in range(1, min(k, i) + 1):  # the last block is arr[i - length : i]
                block_max = max(block_max, arr[i - length])
                best[i] = max(best[i], best[i - length] + block_max * length)
        return best[n]
