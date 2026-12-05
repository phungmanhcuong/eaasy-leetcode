class Solution:
    def findMaximizedCapital(self, k: int, w: int, profits: List[int], capital: List[int]) -> int:
        done = [False] * len(profits)
        for _ in range(k):
            best = -1
            for i, (p, c) in enumerate(zip(profits, capital)):
                if not done[i] and c <= w and (best == -1 or p > profits[best]):
                    best = i
            if best == -1:
                break
            done[best] = True
            w += profits[best]
        return w
