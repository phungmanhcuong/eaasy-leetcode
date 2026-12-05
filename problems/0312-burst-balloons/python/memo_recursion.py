class Solution:
    def maxCoins(self, nums: List[int]) -> int:
        a = [1] + nums + [1]

        @cache
        def best(l: int, r: int) -> int:
            """Most coins from bursting every balloon strictly between l and r."""
            if r - l < 2:
                return 0  # nothing in between
            # k is burst last: its neighbours are then l and r
            return max(best(l, k) + a[l] * a[k] * a[r] + best(k, r) for k in range(l + 1, r))

        return best(0, len(a) - 1)
