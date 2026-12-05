class Solution:
    def maxScore(self, cardPoints: List[int], k: int) -> int:
        n = len(cardPoints)
        total = best = sum(cardPoints[:k])  # start: all k cards from the left
        for i in range(1, k + 1):
            total += cardPoints[n - i] - cardPoints[k - i]  # one fewer from the left, one more from the right
            best = max(best, total)
        return best
