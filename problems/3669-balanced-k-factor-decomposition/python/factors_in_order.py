class Solution:
    def minDifference(self, n: int, k: int) -> List[int]:
        best, best_diff = None, inf

        def search(left: int, low: int, cur: List[int]) -> None:
            """Choose factors in non-decreasing order; left is what still has to be split."""
            nonlocal best, best_diff
            if len(cur) == k - 1:
                if left >= low:  # the last factor takes the rest
                    factors = cur + [left]
                    if factors[-1] - factors[0] < best_diff:
                        best, best_diff = factors, factors[-1] - factors[0]
                return
            f = low
            while f * f <= left or f == low:
                if left % f == 0 and f <= left:
                    search(left // f, f, cur + [f])
                if f * f > left:
                    break
                f += 1

        search(n, 1, [])
        return best
