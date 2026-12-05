class Solution:
    def guessNumber(self, n: int) -> int:
        lo, hi = 1, n
        while lo <= hi:
            third = (hi - lo) // 3
            m1, m2 = lo + third, hi - third
            g1 = guess(m1)
            if g1 == 0:
                return m1
            if g1 < 0:
                hi = m1 - 1  # the pick is below m1
                continue
            g2 = guess(m2)
            if g2 == 0:
                return m2
            if g2 > 0:
                lo = m2 + 1  # the pick is above m2
            else:
                lo, hi = m1 + 1, m2 - 1  # the pick is strictly between m1 and m2
        return -1  # not reached: the pick is always in 1..n
