class Solution:
    def countCombinations(self, pieces: List[str], positions: List[List[int]]) -> int:
        rook = [(1, 0), (-1, 0), (0, 1), (0, -1)]
        bishop = [(1, 1), (1, -1), (-1, 1), (-1, -1)]
        moves = []  # per piece: (dr, dc, steps)
        for piece, (r, c) in zip(pieces, positions):
            dirs = (rook if piece != "bishop" else []) + (bishop if piece != "rook" else [])
            options = [(0, 0, 0)]  # staying put
            for dr, dc in dirs:
                s = 1
                while 1 <= r + dr * s <= 8 and 1 <= c + dc * s <= 8:
                    options.append((dr, dc, s))
                    s += 1
            moves.append(options)

        def valid(combo) -> bool:
            """Simulate second by second: no two pieces may share a square at the same time."""
            for t in range(1, 8):
                seen = set()
                for (r, c), (dr, dc, s) in zip(positions, combo):
                    k = min(t, s)  # a piece stops once it reaches its target
                    square = (r + dr * k, c + dc * k)
                    if square in seen:
                        return False
                    seen.add(square)
            return True

        return sum(valid(combo) for combo in product(*moves))
