class Solution:
    def minimumCost(self, nums: List[int]) -> int:
        a = sorted(nums)
        n = len(a)

        def is_pal(x: int) -> bool:
            s = str(x)
            return s == s[::-1]

        best = inf
        for mid in {a[(n - 1) // 2], a[n // 2]}:  # both middle values (same for odd n)
            down = mid
            while not is_pal(down):
                down -= 1  # closest palindrome at or below the median
            up = mid
            while not is_pal(up):
                up += 1  # closest palindrome at or above the median
            for y in (down, up):
                best = min(best, sum(abs(x - y) for x in a))
        return best
