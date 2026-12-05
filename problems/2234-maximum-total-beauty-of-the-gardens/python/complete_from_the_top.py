class Solution:
    def maximumBeauty(self, flowers: List[int], newFlowers: int, target: int, full: int, partial: int) -> int:
        f = sorted(min(x, target) for x in flowers)  # more than target never helps
        n = len(f)
        pre = list(accumulate(f, initial=0))
        already_full = sum(1 for x in f if x == target)
        if already_full == n:
            return n * full
        best = 0
        for j in range(n - already_full, -1, -1):  # gardens j..n-1 complete, 0..j-1 incomplete
            cost = (n - j) * target - (pre[n] - pre[j])  # fill the top n - j gardens
            if cost > newFlowers:
                break  # filling more gardens only costs more
            left = newFlowers - cost
            score = (n - j) * full
            if j:
                lo, hi = 1, j  # the largest k whose k smallest gardens can all be raised to f[k - 1]
                while lo < hi:
                    mid = (lo + hi + 1) // 2
                    if f[mid - 1] * mid - pre[mid] <= left:
                        lo = mid
                    else:
                        hi = mid - 1
                score += min(target - 1, (left + pre[lo]) // lo) * partial  # spread evenly over those k
            best = max(best, score)
        return best
