class Solution:
    def executeInstructions(self, n: int, startPos: List[int], s: str) -> List[int]:
        step = {"L": (0, -1), "R": (0, 1), "U": (-1, 0), "D": (1, 0)}
        res = []
        for i in range(len(s)):
            r, c = startPos
            moves = 0
            for d in s[i:]:
                r, c = r + step[d][0], c + step[d][1]
                if not (0 <= r < n and 0 <= c < n):
                    break  # this move would leave the grid
                moves += 1
            res.append(moves)
        return res
