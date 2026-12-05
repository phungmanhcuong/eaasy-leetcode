class Solution:
    def maximizeSquareArea(self, m: int, n: int, hFences: List[int], vFences: List[int]) -> int:
        def gaps(fences: List[int], last: int) -> set:
            """Every distance between two fences, counting the borders at 1 and last."""
            f = fences + [1, last]
            return {abs(a - b) for i, a in enumerate(f) for b in f[i + 1:]}

        common = gaps(hFences, m) & gaps(vFences, n)  # sides that fit both ways
        return max(common) ** 2 % 1_000_000_007 if common else -1
