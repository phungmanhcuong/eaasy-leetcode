class Solution:
    def minTime(self, s: str, order: List[int], k: int) -> int:
        n = len(s)
        if n * (n + 1) // 2 < k:
            return -1  # even all substrings are not enough

        def with_star(t: int) -> int:
            """Substrings containing a star after stars are placed at times 0..t."""
            star = [False] * n
            for i in order[:t + 1]:
                star[i] = True
            total, run = n * (n + 1) // 2, 0  # run: length of the current star-free gap
            for i in range(n):
                run = 0 if star[i] else run + 1
                total -= run  # star-free substrings ending at i
            return total

        lo, hi = 0, n - 1
        while lo < hi:
            mid = (lo + hi) // 2
            if with_star(mid) >= k:
                hi = mid
            else:
                lo = mid + 1
        return lo
