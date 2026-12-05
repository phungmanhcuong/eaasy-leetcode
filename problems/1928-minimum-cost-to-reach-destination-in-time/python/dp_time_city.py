class Solution:
    def minCost(self, maxTime: int, edges: List[List[int]], passingFees: List[int]) -> int:
        n = len(passingFees)
        best = [[inf] * n for _ in range(maxTime + 1)]  # best[t][v]: cheapest fees in city v at exactly time t
        best[0][0] = passingFees[0]
        for t in range(1, maxTime + 1):
            row = best[t]
            for a, b, time in edges:  # roads go both ways
                if time <= t:
                    earlier = best[t - time]
                    if earlier[a] + passingFees[b] < row[b]:
                        row[b] = earlier[a] + passingFees[b]
                    if earlier[b] + passingFees[a] < row[a]:
                        row[a] = earlier[b] + passingFees[a]
        answer = min(best[t][n - 1] for t in range(maxTime + 1))
        return -1 if answer == inf else answer
