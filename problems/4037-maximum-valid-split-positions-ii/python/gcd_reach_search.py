class Solution:
    def maxValidSplits(self, nums: List[int]) -> int:
        n = len(nums)
        table = [nums[:]]  # table[p][i] = gcd of nums[i .. i + 2^p - 1]
        p = 1
        while (1 << p) <= n:
            prev, h = table[-1], 1 << (p - 1)
            table.append([gcd(prev[i], prev[i + h]) for i in range(n - (1 << p) + 1)])
            p += 1

        def rng(l: int, r: int) -> int:  # gcd of nums[l .. r], 0 if empty
            if l > r:
                return 0
            p = (r - l + 1).bit_length() - 1
            return gcd(table[p][l], table[p][r - (1 << p) + 1])

        def without(l: int, r: int, skip: int) -> int:  # gcd of nums[l .. r] leaving out index skip
            if skip < l or skip > r:
                return rng(l, r)
            return gcd(rng(l, skip - 1), rng(skip + 1, r))

        def score(skip: int) -> int:
            m = n if skip < 0 else n - 1
            if m < 2:
                return 0
            idx = (lambda a: a + 1 if a >= skip else a) if skip >= 0 else (lambda a: a)  # position in nums of arr[a]
            whole = without(0, n - 1, skip)
            lo, hi = 0, m - 1
            while lo < hi:  # first a whose prefix arr[0 .. a] already has gcd = whole
                mid = (lo + hi) // 2
                if without(0, idx(mid), skip) == whole:
                    hi = mid
                else:
                    lo = mid + 1
            first = lo
            lo, hi = 0, m - 1
            while lo < hi:  # last b whose suffix arr[b ..] still has gcd = whole
                mid = (lo + hi + 1) // 2
                if without(idx(mid), n - 1, skip) == whole:
                    lo = mid
                else:
                    hi = mid - 1
            return max(0, lo - first)  # splits after positions first .. lo - 1

        return max(score(skip) for skip in range(-1, n))  # -1: remove nothing
