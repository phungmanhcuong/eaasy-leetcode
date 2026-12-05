class Solution:
    def subsequencesWithMiddleMode(self, nums: List[int]) -> int:
        mod = 10**9 + 7
        n = len(nums)
        left, right = Counter(), Counter(nums)  # counts before and after i

        def c2(m: int) -> int:
            return m * (m - 1) // 2

        total = 0
        for i, x in enumerate(nums):
            right[x] -= 1
            lx, rx = left[x], right[x]
            lo, ro = i - lx, n - 1 - i - rx  # non-x numbers on each side
            # x appears at least 3 times: p x's on the left, q on the right, p + q >= 2
            for p in range(3):
                for q in range(3):
                    if p + q >= 2:
                        total += comb(lx, p) * comb(lo, 2 - p) * comb(rx, q) * comb(ro, 2 - q)
            # x appears exactly twice: the other three must all differ
            others = [y for y in left.keys() | right.keys() if y != x]
            diff_l = c2(lo) - sum(c2(left[y]) for y in others)  # left pairs with different values
            diff_r = c2(ro) - sum(c2(right[y]) for y in others)
            cross_r = sum(left[y] * right[y] * (ro - right[y]) for y in others)
            cross_l = sum(right[y] * left[y] * (lo - left[y]) for y in others)
            total += lx * (lo * diff_r - cross_r)  # second x on the left
            total += rx * (ro * diff_l - cross_l)  # second x on the right
            left[x] += 1
        return total % mod
