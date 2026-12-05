class Solution:
    def minMovesToCaptureTheQueen(self, a: int, b: int, c: int, d: int, e: int, f: int) -> int:
        # rook at (a, b), bishop at (c, d), queen at (e, f)
        def between(x: int, m: int, y: int) -> bool:
            return min(x, y) < m < max(x, y)

        if a == e and not (c == a and between(b, d, f)):
            return 1  # same row, bishop not in the way
        if b == f and not (d == b and between(a, c, e)):
            return 1  # same column, bishop not in the way
        if c - d == e - f and not (a - b == c - d and between(c, a, e)):
            return 1  # same diagonal, rook not in the way
        if c + d == e + f and not (a + b == c + d and between(c, a, e)):
            return 1  # same anti-diagonal, rook not in the way
        return 2  # the rook can always get there in two moves
