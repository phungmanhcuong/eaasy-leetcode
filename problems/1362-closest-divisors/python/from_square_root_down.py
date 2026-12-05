class Solution:
    def closestDivisors(self, num: int) -> List[int]:
        def closest(x: int) -> List[int]:
            """The two factors of x that are closest to each other."""
            for d in range(isqrt(x), 0, -1):
                if x % d == 0:
                    return [d, x // d]  # the first divisor below the square root is the closest pair
            return [1, x]

        a, b = closest(num + 1), closest(num + 2)
        return a if a[1] - a[0] <= b[1] - b[0] else b
