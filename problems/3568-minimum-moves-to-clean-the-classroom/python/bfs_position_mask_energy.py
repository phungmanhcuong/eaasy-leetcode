class Solution:
    def minMoves(self, classroom: List[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])
        litter = {}
        for i, row in enumerate(classroom):
            for j, ch in enumerate(row):
                if ch == "L":
                    litter[(i, j)] = len(litter)
                elif ch == "S":
                    start = (i, j)
        full = (1 << len(litter)) - 1
        if full == 0:
            return 0
        best_energy = {(start, 0): energy}  # most energy seen at (position, mask)
        level = [(start[0], start[1], 0, energy)]
        moves = 0
        while level:
            moves += 1  # one BFS level per move
            nxt = []
            for i, j, mask, e in level:
                if e == 0:
                    continue  # no energy left to move
                for a, b in ((i + 1, j), (i - 1, j), (i, j + 1), (i, j - 1)):
                    if not (0 <= a < m and 0 <= b < n) or classroom[a][b] == "X":
                        continue
                    ne = energy if classroom[a][b] == "R" else e - 1  # reset spot refills
                    nm = mask | (1 << litter[(a, b)]) if (a, b) in litter else mask
                    if nm == full:
                        return moves
                    if ne > best_energy.get(((a, b), nm), -1):  # only worth it with more energy
                        best_energy[((a, b), nm)] = ne
                        nxt.append((a, b, nm, ne))
            level = nxt
        return -1
