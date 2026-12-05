class Solution:
    def maxSum(self, nums: List[int], k: int) -> int:
        n = len(nums)
        order = sorted(range(n), key=lambda i: (nums[i], i))
        rank = [0] * n
        by_rank = [nums[i] for i in order]  # value of each rank (ranks are unique)
        for r, i in enumerate(order):
            rank[i] = r
        all_ = [0] * (n + 1)  # Fenwick sums of every value
        for r, v in enumerate(by_rank):
            p = r + 1
            while p <= n:
                all_[p] += v
                p += p & -p
        total = sum(nums)
        top = 1 << (n.bit_length() - 1)

        def smallest(t: int, out: bool, cnt, sm):
            """Among window (or outside) values: (sum of the t smallest, the t-th smallest value)."""
            if t <= 0:
                return 0, -inf
            pos = acc = 0
            step = top
            while step:
                p = pos + step
                if p <= n:
                    c = (p & -p) - cnt[p] if out else cnt[p]
                    if c < t:
                        pos = p
                        t -= c
                        acc += all_[p] - sm[p] if out else sm[p]
                step >>= 1
            return acc + by_rank[pos], by_rank[pos]  # rank pos is the t-th one

        best = -inf
        for i in range(n):
            cnt, sm = [0] * (n + 1), [0] * (n + 1)  # Fenwick counts and sums of the window's values
            window_sum = 0
            for j in range(i, n):
                p = rank[j] + 1
                while p <= n:  # add nums[j] to the window
                    cnt[p] += 1
                    sm[p] += nums[j]
                    p += p & -p
                window_sum += nums[j]
                length = j - i + 1
                outside = n - length
                lo, hi = 0, min(k, length, outside)
                while lo < hi:  # most trades where the outside number is still bigger
                    mid = (lo + hi + 1) // 2
                    if smallest(mid, False, cnt, sm)[1] < smallest(outside - mid + 1, True, cnt, sm)[1]:
                        lo = mid
                    else:
                        hi = mid - 1
                gain = (total - window_sum - smallest(outside - lo, True, cnt, sm)[0]) - smallest(lo, False, cnt, sm)[0]
                best = max(best, window_sum + gain)
        return best
