class Solution:
    def maximumSum(self, nums: List[int], m: int, l: int, r: int) -> int:
        n = len(nums)
        pre = [0]
        for x in nums:
            pre.append(pre[-1] + x)

        def solve(penalty: int):
            """Best of (total - penalty * count), and the fewest subarrays that reach it."""
            val, cnt = [0] * (n + 1), [0] * (n + 1)
            window = deque()  # starts t ordered by (val[t] - pre[t], fewer subarrays)
            for i in range(1, n + 1):
                t = i - l
                if t >= 0:
                    kt = (val[t] - pre[t], -cnt[t])
                    while window and (val[window[-1]] - pre[window[-1]], -cnt[window[-1]]) <= kt:
                        window.pop()  # t is at least as good and newer
                    window.append(t)
                while window and window[0] < i - r:
                    window.popleft()
                val[i], cnt[i] = val[i - 1], cnt[i - 1]
                if window:
                    s = window[0]
                    v, c = val[s] - pre[s] + pre[i] - penalty, cnt[s] + 1
                    if v > val[i] or (v == val[i] and c < cnt[i]):
                        val[i], cnt[i] = v, c
            return val[n], cnt[n]

        def best_single() -> int:  # the largest single subarray sum with length in [l, r]
            best, window = -inf, deque()  # starts with the smallest prefix sum at the front
            for i in range(1, n + 1):
                t = i - l
                if t >= 0:
                    while window and pre[window[-1]] >= pre[t]:
                        window.pop()
                    window.append(t)
                while window and window[0] < i - r:
                    window.popleft()
                if window:
                    best = max(best, pre[i] - pre[window[0]])
            return best

        value, count = solve(0)
        if count == 0:
            return best_single()  # every subarray sum hurts: take the least bad one
        if count <= m:
            return value
        lo, hi = 0, 20_000_000_001  # above any subarray sum, so no subarray is worth taking
        while lo < hi:  # smallest penalty that uses at most m subarrays
            mid = (lo + hi) // 2
            if solve(mid)[1] <= m:
                hi = mid
            else:
                lo = mid + 1
        return solve(lo)[0] + lo * m
