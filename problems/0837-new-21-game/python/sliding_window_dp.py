class Solution:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        if k == 0 or n >= k - 1 + maxPts:
            return 1.0  # no draw, or even the highest possible final score is within n
        prob = [0.0] * (n + 1)  # prob[i]: probability of having exactly i points at some moment
        prob[0] = 1.0
        window = 1.0  # sum of prob[j] over the scores j < k from which i can be reached in one draw
        res = 0.0
        for i in range(1, n + 1):
            prob[i] = window / maxPts
            if i < k:
                window += prob[i]  # from i another card is drawn
            else:
                res += prob[i]  # the game stops at i, and i <= n
            if i >= maxPts:
                window -= prob[i - maxPts]  # too far back to reach i + 1
        return res
