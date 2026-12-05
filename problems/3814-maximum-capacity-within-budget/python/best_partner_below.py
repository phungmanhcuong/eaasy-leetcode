class Solution:
    def maxCapacity(self, costs: List[int], capacity: List[int], budget: int) -> int:
        items = sorted(zip(costs, capacity))
        c = [x for x, _ in items]
        pref_best = list(accumulate((cap for _, cap in items), max))  # best capacity among positions 0 .. i
        best = 0
        for i, (cost, cap) in enumerate(items):
            if cost >= budget:
                break  # too expensive even alone (and so is everything after)
            best = max(best, cap)  # alone
            j = bisect_left(c, budget - cost, 0, i)  # earlier partners with cost < budget - cost
            if j > 0:
                best = max(best, cap + pref_best[j - 1])
        return best
