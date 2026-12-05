class Solution:
    def reachingPoints(self, sx: int, sy: int, tx: int, ty: int) -> bool:
        while tx > sx and ty > sy and tx != ty:
            # the larger coordinate was the last one changed; undo all consecutive steps of that kind
            if tx > ty:
                tx %= ty
            else:
                ty %= tx
        if tx == sx and ty == sy:
            return True
        if tx == sx:
            return ty > sy and (ty - sy) % sx == 0  # only y can still shrink, in steps of sx
        if ty == sy:
            return tx > sx and (tx - sx) % sy == 0
        return False
