class Solution:
    def countPermutations(self, complexity: List[int]) -> int:
        mod = 10**9 + 7
        ways = 1
        for i in range(1, len(complexity)):
            if complexity[i] <= complexity[0]:
                return 0  # nothing can ever unlock this computer
            ways = ways * i % mod  # (n - 1)!
        return ways
