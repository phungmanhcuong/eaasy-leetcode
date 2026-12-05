class Solution:
    def maxTotalValue(self, nums: List[int], k: int) -> int:
        n = len(nums)
        mx, mn = [nums[:]], [nums[:]]  # sparse tables for range max and min
        step = 1
        while 2 * step <= n:
            pm, pn = mx[-1], mn[-1]
            mx.append([max(pm[i], pm[i + step]) for i in range(len(pm) - step)])
            mn.append([min(pn[i], pn[i + step]) for i in range(len(pn) - step)])
            step *= 2

        def value(l: int, r: int) -> int:
            j = (r - l + 1).bit_length() - 1
            return max(mx[j][l], mx[j][r - (1 << j) + 1]) - min(mn[j][l], mn[j][r - (1 << j) + 1])

        heap = [(-value(0, n - 1), 0, n - 1)]  # best value first
        seen = {(0, n - 1)}
        total = 0
        for _ in range(k):
            if not heap:
                break
            v, l, r = heapq.heappop(heap)
            total -= v
            if l < r:  # its two shorter neighbours can only be worth less or the same
                for a, b in ((l + 1, r), (l, r - 1)):
                    if (a, b) not in seen:
                        seen.add((a, b))
                        heapq.heappush(heap, (-value(a, b), a, b))
        return total
