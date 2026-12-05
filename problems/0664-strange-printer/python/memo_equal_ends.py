class Solution:
    def strangePrinter(self, s: str) -> int:
        @cache
        def turns(i: int, j: int) -> int:
            if i == j:
                return 1
            if s[i] == s[j]:
                return turns(i, j - 1)  # the turn that prints s[i] can run to j at no cost
            return min(turns(i, k) + turns(k + 1, j) for k in range(i, j))

        return turns(0, len(s) - 1)
