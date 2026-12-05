class Solution:
    def minimizeSet(self, divisor1: int, divisor2: int, uniqueCnt1: int, uniqueCnt2: int) -> int:
        lcm = divisor1 // gcd(divisor1, divisor2) * divisor2
        lo, hi = 1, 10**10
        while lo < hi:  # the smallest x that leaves enough numbers for both arrays
            x = (lo + hi) // 2
            for1 = x - x // divisor1  # numbers arr1 may use
            for2 = x - x // divisor2
            for_any = x - x // lcm  # numbers at least one array may use
            if for1 >= uniqueCnt1 and for2 >= uniqueCnt2 and for_any >= uniqueCnt1 + uniqueCnt2:
                hi = x
            else:
                lo = x + 1
        return lo
