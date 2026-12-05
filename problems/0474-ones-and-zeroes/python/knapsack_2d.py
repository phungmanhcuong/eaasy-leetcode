class Solution:
    def findMaxForm(self, strs: List[str], m: int, n: int) -> int:
        best = [[0] * (n + 1) for _ in range(m + 1)]  # best[z][o]: most strings using at most z zeros and o ones
        for s in strs:
            zeros = s.count("0")
            ones = len(s) - zeros
            for z in range(m, zeros - 1, -1):  # both capacities downwards: each string is used at most once
                row, src = best[z], best[z - zeros]
                for o in range(n, ones - 1, -1):
                    if src[o - ones] + 1 > row[o]:
                        row[o] = src[o - ones] + 1
        return best[m][n]
