class Solution:
    def calculateMinimumHP(self, dungeon: List[List[int]]) -> int:
        n = len(dungeon[0])
        # need[c]: health required on ENTERING cell (r, c) to reach the princess alive
        need = [inf] * (n + 1)
        need[n - 1] = 1  # "after the princess' room" the knight must still have 1 point
        for row in reversed(dungeon):
            for c in range(n - 1, -1, -1):
                nxt = min(need[c], need[c + 1])  # the cheaper of going down and going right
                need[c] = max(1, nxt - row[c])  # never below 1, even with a large orb here
        return need[0]
