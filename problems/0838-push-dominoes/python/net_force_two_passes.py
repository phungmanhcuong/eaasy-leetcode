class Solution:
    def pushDominoes(self, dominoes: str) -> str:
        n = len(dominoes)
        force = [0] * n
        f = 0  # strength of the push to the right arriving here: n at an R, one less per step
        for i, c in enumerate(dominoes):
            f = n if c == "R" else 0 if c == "L" else max(f - 1, 0)
            force[i] += f
        f = 0
        for i in range(n - 1, -1, -1):
            c = dominoes[i]
            f = n if c == "L" else 0 if c == "R" else max(f - 1, 0)
            force[i] -= f  # pushes to the left count negatively
        return "".join("R" if x > 0 else "L" if x < 0 else "." for x in force)
