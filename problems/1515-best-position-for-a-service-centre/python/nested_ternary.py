class Solution:
    def getMinDistSum(self, positions: List[List[int]]) -> float:
        def total(x: float, y: float) -> float:
            return sum(sqrt((px - x) ** 2 + (py - y) ** 2) for px, py in positions)

        def ternary(f) -> float:
            """Smallest value of a convex function f on [0, 100]."""
            lo, hi = 0.0, 100.0
            for _ in range(100):
                m1, m2 = lo + (hi - lo) / 3, hi - (hi - lo) / 3
                if f(m1) < f(m2):
                    hi = m2
                else:
                    lo = m1
            return f((lo + hi) / 2)

        # for each x, the best y; then the best x
        return ternary(lambda x: ternary(lambda y: total(x, y)))
