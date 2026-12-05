class Solution:
    def dieSimulator(self, n: int, rollMax: List[int]) -> int:
        mod = 1_000_000_007
        ways = [[0] * 6 for _ in range(n + 1)]  # ways[i][f]: valid sequences of length i ending with face f
        total = [1] + [0] * n  # all valid sequences of length i; the empty one ends with no face
        for i in range(1, n + 1):
            for f in range(6):
                # the sequence ends with a run of exactly k copies of f, preceded by something not ending in f
                ways[i][f] = sum(total[i - k] - ways[i - k][f] for k in range(1, min(rollMax[f], i) + 1)) % mod
            total[i] = sum(ways[i]) % mod
        return total[n]
