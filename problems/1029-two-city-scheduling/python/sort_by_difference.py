class Solution:
    def twoCitySchedCost(self, costs: List[List[int]]) -> int:
        # how much is saved (or lost) by choosing A over B, most favourable to A first
        ordered = sorted(costs, key=lambda c: c[0] - c[1])
        n = len(costs) // 2
        return sum(a for a, _ in ordered[:n]) + sum(b for _, b in ordered[n:])  # first half to A, rest to B
