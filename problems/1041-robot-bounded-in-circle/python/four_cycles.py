class Solution:
    def isRobotBounded(self, instructions: str) -> bool:
        x = y = 0
        dx, dy = 0, 1
        for c in instructions * 4:
            if c == "G":
                x, y = x + dx, y + dy
            elif c == "R":
                dx, dy = dy, -dx
            else:
                dx, dy = -dy, dx
        return (x, y) == (0, 0)  # after four cycles the heading is north again in every case
