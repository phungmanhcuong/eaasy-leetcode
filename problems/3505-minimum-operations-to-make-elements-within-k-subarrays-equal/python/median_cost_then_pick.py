class Solution:
    def minOperations(self, nums: List[int], x: int, k: int) -> int:
        n = len(nums)
        vals = sorted(nums)
        cnt, sm = [0] * (n + 1), [0] * (n + 1)  # Fenwick trees over value ranks: counts and sums

        def add(i: int, c: int, s: int) -> None:
            while i <= n:
                cnt[i] += c
                sm[i] += s
                i += i & -i

        def prefix(tree, i: int) -> int:
            r = 0
            while i:
                r += tree[i]
                i -= i & -i
            return r

        def kth(k: int) -> int:
            """Smallest rank whose prefix count reaches k."""
            pos, step = 0, 1 << n.bit_length()
            while step:
                if pos + step <= n and cnt[pos + step] < k:
                    pos += step
                    k -= cnt[pos]
                step >>= 1
            return pos + 1

        rank = lambda v: bisect_left(vals, v) + 1
        cost = []  # cost[i]: make nums[i .. i+x-1] equal
        total = 0
        for i, v in enumerate(nums):
            add(rank(v), 1, v)
            total += v
            if i >= x:
                add(rank(nums[i - x]), -1, -nums[i - x])  # slide the window
                total -= nums[i - x]
            if i >= x - 1:
                r = kth((x + 1) // 2)  # rank of the median
                med = vals[r - 1]
                low_cnt, low_sum = prefix(cnt, r), prefix(sm, r)
                cost.append(med * low_cnt - low_sum + (total - low_sum) - med * (x - low_cnt))
        prev = [0] * (n + 1)  # 0 windows cost nothing
        for j in range(1, k + 1):
            cur = [inf] * (n + 1)
            for i in range(j * x, n + 1):
                cur[i] = min(cur[i - 1], prev[i - x] + cost[i - x])  # skip i, or the last window ends at i
            prev = cur
        return prev[n]
