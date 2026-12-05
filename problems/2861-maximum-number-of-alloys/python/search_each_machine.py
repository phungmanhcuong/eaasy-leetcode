class Solution:
    def maxNumberOfAlloys(self, n: int, k: int, budget: int, composition: List[List[int]], stock: List[int],
                          cost: List[int]) -> int:
        best = 0
        for need in composition:  # one machine makes all alloys
            lo, hi = 0, budget + max(stock)  # each alloy needs at least 1 unit of each metal
            while lo < hi:
                mid = (lo + hi + 1) // 2
                spend = sum(max(0, mid * need[i] - stock[i]) * cost[i] for i in range(n))  # metal we must buy
                if spend <= budget:
                    lo = mid  # mid alloys are affordable
                else:
                    hi = mid - 1
            best = max(best, lo)
        return best
