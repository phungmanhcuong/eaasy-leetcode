class Solution:
    def findMinimumTime(self, strength: List[int], k: int) -> int:
        n = len(strength)
        best = [inf] * (1 << n)  # best[mask]: least time to break the locks in mask
        best[0] = 0
        for mask in range(1 << n):
            if best[mask] == inf:
                continue
            x = 1 + k * bin(mask).count("1")  # energy gained per minute now
            for i in range(n):
                if not mask >> i & 1:
                    nxt = mask | 1 << i
                    best[nxt] = min(best[nxt], best[mask] + -(-strength[i] // x))  # minutes needed
        return best[-1]
