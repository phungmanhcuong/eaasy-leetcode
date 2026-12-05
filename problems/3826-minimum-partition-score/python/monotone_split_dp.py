class Solution:
    def minPartitionScore(self, nums: List[int], k: int) -> int:
        n = len(nums)
        pre = [0] + list(accumulate(nums))

        def cost(j: int, i: int) -> int:  # value of the piece nums[j .. i - 1]
            s = pre[i] - pre[j]
            return s * (s + 1) // 2

        prev = [0] + [cost(0, i) for i in range(1, n + 1)]  # best score of the first i numbers with g - 1 pieces
        prev_cut = [0] * (n + 1)  # where its last piece started
        for g in range(2, k + 1):
            cur, cur_cut = [0] * (n + 1), [0] * (n + 1)
            for i in range(n, g - 1, -1):  # right to left, so cur_cut[i + 1] is known
                lo = max(prev_cut[i], g - 1)
                hi = min(cur_cut[i + 1], i - 1) if i < n else i - 1
                best, arg = inf, lo
                for j in range(lo, hi + 1):  # the last piece is nums[j .. i - 1]
                    v = prev[j] + cost(j, i)
                    if v < best:
                        best, arg = v, j
                cur[i], cur_cut[i] = best, arg
            prev, prev_cut = cur, cur_cut
        return prev[n]
