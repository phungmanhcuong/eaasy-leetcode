class Solution:
    def minimumCost(self, source: str, target: str, original: List[str], changed: List[str], cost: List[int]) -> int:
        d = [[0 if i == j else inf for j in range(26)] for i in range(26)]  # cheapest way to turn i into j
        for a, b, c in zip(original, changed, cost):
            a, b = ord(a) - 97, ord(b) - 97
            d[a][b] = min(d[a][b], c)
        for k in range(26):  # allow going through letter k
            for i in range(26):
                for j in range(26):
                    if d[i][k] + d[k][j] < d[i][j]:
                        d[i][j] = d[i][k] + d[k][j]
        total = 0
        for s, t in zip(source, target):
            c = d[ord(s) - 97][ord(t) - 97]
            if c == inf:
                return -1  # this letter can never become the target letter
            total += c
        return total
