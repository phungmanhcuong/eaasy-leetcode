class Solution:
    def isRobotBounded(self, instructions: str) -> bool:
        x = y = 0
        dx, dy = 0, 1  # facing north
        for c in instructions:
            if c == "G":
                x, y = x + dx, y + dy
            elif c == "R":
                dx, dy = dy, -dx  # rotate the heading by 90 degrees clockwise
            else:
                dx, dy = -dy, dx
        # back at the start, or turned: the displacement rotates and cancels within four cycles
        return (x, y) == (0, 0) or (dx, dy) != (0, 1)
