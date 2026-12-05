class Solution:
    def maxScore(self, n: int, k: int, stayScore: List[List[int]], travelScore: List[List[int]]) -> int:
        best = [0] * n  # top score so far ending in each city (start anywhere)
        for day in range(k):
            best = [max(best[c] + stayScore[day][c],  # stay
                        max(best[p] + travelScore[p][c] for p in range(n) if p != c))  # move from p
                    for c in range(n)] if n > 1 else [best[0] + stayScore[day][0]]
        return max(best)
