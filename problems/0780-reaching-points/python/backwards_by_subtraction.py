class Solution:
    def reachingPoints(self, sx: int, sy: int, tx: int, ty: int) -> bool:
        while tx >= sx and ty >= sy:
            if tx == sx and ty == sy:
                return True
            if tx == ty:
                return False  # (a, a) has no predecessor with positive coordinates
            if tx > ty:
                tx -= ty  # the last move was (x, y) -> (x + y, y)
            else:
                ty -= tx
        return False
