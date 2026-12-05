class Solution:
    def countSuffix(self, nums: List[int], target: List[int]) -> List[int]:
        n, m = len(nums), len(target)
        s = nums + [-1] + target  # Z-function: common prefix of nums and target[k:]
        z = [0] * len(s)
        l = r = 0
        for i in range(1, len(s)):
            if i < r:
                z[i] = min(r - i, z[i - l])
            while i + z[i] < len(s) and s[z[i]] == s[i + z[i]]:
                z[i] += 1
            if i + z[i] > r:
                l, r = i, i + z[i]
        run_start = [0] * m  # where the non-increasing run ending at e starts
        for e in range(m):
            run_start[e] = run_start[e - 1] if e > 0 and target[e - 1] >= target[e] else e
        diff = Counter(nums)  # count in nums minus count in the window
        unequal = len(diff)
        ans = [0] * (m - n + 1)
        for e in range(m):
            for v, d in ((target[e], -1),) + (((target[e - n], 1),) if e >= n else ()):
                before = diff[v] != 0
                diff[v] += d
                unequal += (diff[v] != 0) - before
            k = e - n + 1  # the window is target[k .. e]
            if k < 0 or unequal:
                continue  # not the same numbers
            lcp = min(z[n + 1 + k], n)
            lo = max(run_start[e], k) - k  # the sorted part must be non-increasing
            hi = min(lcp, n - 1)  # the part before i must match nums
            ans[k] = max(0, hi - lo + 1)
        return ans
