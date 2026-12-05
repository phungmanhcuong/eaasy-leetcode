class Solution:
    def maxProfitAssignment(self, difficulty: List[int], profit: List[int], worker: List[int]) -> int:
        top = max(worker)
        best = [0] * (top + 1)  # best[d]: highest profit of a job with difficulty exactly d, then <= d
        for d, p in zip(difficulty, profit):
            if d <= top and p > best[d]:
                best[d] = p
        for d in range(1, top + 1):
            if best[d - 1] > best[d]:
                best[d] = best[d - 1]  # prefix maximum
        return sum(best[w] for w in worker)
