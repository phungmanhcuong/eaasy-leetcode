class Solution:
    def judgeCircle(self, moves: str) -> bool:
        step = {"U": (0, 1), "D": (0, -1), "R": (1, 0), "L": (-1, 0)}
        x = y = 0
        for c in moves:
            dx, dy = step[c]
            x += dx
            y += dy
        return x == 0 and y == 0
