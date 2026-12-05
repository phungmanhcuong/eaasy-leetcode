class Solution:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        if k == 0:
            return 1.0
        top = k - 1 + maxPts  # the highest score the game can end with
        prob = [0.0] * (top + 1)
        prob[0] = 1.0
        for i in range(1, top + 1):
            # the previous score j was below k (a card was drawn) and within maxPts of i
            prob[i] = sum(prob[max(0, i - maxPts):min(i, k)]) / maxPts
        return sum(prob[k:min(n, top) + 1])
