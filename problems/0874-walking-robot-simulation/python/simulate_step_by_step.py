class Solution:
    def robotSim(self, commands: List[int], obstacles: List[List[int]]) -> int:
        blocked = {(x, y) for x, y in obstacles}
        dirs = ((0, 1), (1, 0), (0, -1), (-1, 0))  # north, east, south, west: +1 turns right, +3 turns left
        x = y = d = best = 0
        for cmd in commands:
            if cmd == -1:
                d = (d + 1) % 4
            elif cmd == -2:
                d = (d + 3) % 4
            else:
                dx, dy = dirs[d]
                for _ in range(cmd):
                    if (x + dx, y + dy) in blocked:
                        break  # stay in front of the obstacle; later commands still apply
                    x += dx
                    y += dy
                best = max(best, x * x + y * y)
        return best
