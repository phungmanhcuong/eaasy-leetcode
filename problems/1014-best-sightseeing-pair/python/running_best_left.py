class Solution:
    def maxScoreSightseeingPair(self, values: List[int]) -> int:
        best = -inf
        best_left = values[0]  # largest values[i] + i over the indices passed so far
        for j in range(1, len(values)):
            best = max(best, best_left + values[j] - j)
            best_left = max(best_left, values[j] + j)
        return best
