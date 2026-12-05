class Solution:
    def numberOfPermutations(self, n: int, requirements: List[List[int]]) -> int:
        mod = 1_000_000_007
        need = dict((end, cnt) for end, cnt in requirements)  # required inversions for each prefix end
        top = max(need.values())
        ways = [1] + [0] * top  # ways[j]: prefix orders with j inversions
        for i in range(1, n):
            nxt = [0] * (top + 1)
            for j in range(top + 1):
                # the new element is smaller than `add` of the i earlier ones
                nxt[j] = sum(ways[j - add] for add in range(min(i, j) + 1)) % mod
            ways = nxt
            if i in need:  # keep only the required count
                ways = [w if j == need[i] else 0 for j, w in enumerate(ways)]
        if 0 in need and need[0] != 0:
            return 0
        return ways[need[n - 1]]
