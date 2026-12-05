class Solution:
    def soupServings(self, n: int) -> float:
        if n >= 4800:
            return 1.0
        units = (n + 24) // 25
        p = [[0.0] * (units + 1) for _ in range(units + 1)]
        for a in range(units + 1):
            for b in range(units + 1):
                if a == 0 and b == 0:
                    p[a][b] = 0.5
                elif a == 0:
                    p[a][b] = 1.0
                elif b == 0:
                    p[a][b] = 0.0
                else:
                    # indices below zero mean "empty": clamp them to 0
                    p[a][b] = 0.25 * (p[max(a - 4, 0)][b] + p[max(a - 3, 0)][max(b - 1, 0)]
                                      + p[max(a - 2, 0)][max(b - 2, 0)] + p[a - 1][max(b - 3, 0)])
        return p[units][units]
