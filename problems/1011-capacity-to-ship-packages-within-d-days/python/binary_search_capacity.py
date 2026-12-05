class Solution:
    def shipWithinDays(self, weights: List[int], days: int) -> int:
        def days_needed(capacity: int) -> int:
            needed, load = 1, 0
            for w in weights:
                if load + w > capacity:
                    needed += 1  # this package starts the next day
                    load = 0
                load += w
            return needed

        lo, hi = max(weights), sum(weights)  # must hold the heaviest package; the total needs one day
        while lo < hi:
            mid = (lo + hi) // 2
            if days_needed(mid) <= days:
                hi = mid  # feasible: try a smaller ship
            else:
                lo = mid + 1
        return lo
