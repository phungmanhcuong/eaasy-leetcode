class Solution:
    def edgeScore(self, edges: List[int]) -> int:
        score = [0] * len(edges)
        for i, target in enumerate(edges):
            score[target] += i
        return score.index(max(score))  # index() returns the smallest index on ties
