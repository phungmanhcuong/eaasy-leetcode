class Solution:
    def maxRevenue(self, positions: List[int], revenue: List[int], gap: int, boost: int) -> int:
        n = len(positions)
        pre = [0] * (n + 1)  # pre[i] = best using cities 0 .. i - 1
        for i in range(n):
            j = bisect_right(positions, positions[i] - gap)  # cities before i that are far enough: indices < j
            pre[i + 1] = max(pre[i], revenue[i] + pre[j])
        suf = [0] * (n + 1)  # suf[i] = best using cities i .. n - 1
        for i in range(n - 1, -1, -1):
            j = bisect_left(positions, positions[i] + gap)  # nearest allowed city after i
            suf[i] = max(suf[i + 1], revenue[i] + suf[j])
        best = pre[n]  # no digital board
        for d in range(n):
            left = bisect_right(positions, positions[d] - 2 * gap)
            right = bisect_left(positions, positions[d] + 2 * gap)
            best = max(best, boost * revenue[d] + pre[left] + suf[right])  # far sides never clash
        return best
