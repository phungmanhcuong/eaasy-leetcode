class Solution:
    def canMeasureWater(self, x: int, y: int, target: int) -> bool:
        if target > x + y:
            return False  # more than both jugs hold together
        return target % gcd(x, y) == 0  # every reachable amount is a multiple of the gcd, and all are reachable
