class Solution:
    def mincostTickets(self, days: List[int], costs: List[int]) -> int:
        travel = set(days)
        last = days[-1]
        cost = [0] * (last + 1)  # cost[d]: cheapest way to cover all travel days up to day d
        for d in range(1, last + 1):
            if d not in travel:
                cost[d] = cost[d - 1]  # nothing to pay for today
            else:
                cost[d] = min(
                    cost[d - 1] + costs[0],  # a pass that ends today, of each length
                    cost[max(0, d - 7)] + costs[1],
                    cost[max(0, d - 30)] + costs[2],
                )
        return cost[last]
