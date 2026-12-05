class Solution:
    def distantSubarrays(self, nums: List[int], goal: int, k: int) -> int:
        n = len(nums)
        total = n * (n + 1) // 2
        if k == 0:
            return total  # every sum is at least 0 away
        pre = list(accumulate(nums, initial=0))
        sorted_pre = sorted(pre)
        tree = [0] * (n + 2)

        def count(r: int) -> int:  # how many inserted ranks are < r
            s = 0
            while r > 0:
                s += tree[r]
                r -= r & -r
            return s

        lo, hi = goal - k, goal + k  # a near sum s has lo < s < hi
        near = 0
        for p in pre:
            a = bisect_right(sorted_pre, p - hi)  # earlier prefixes q with p - hi < q < p - lo
            b = bisect_left(sorted_pre, p - lo)
            if a < b:
                near += count(b) - count(a)
            i = bisect_left(sorted_pre, p) + 1
            while i <= n + 1:
                tree[i] += 1
                i += i & -i
        return total - near
