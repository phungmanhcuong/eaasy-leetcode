class Solution:
    def mincostTickets(self, days: List[int], costs: List[int]) -> int:
        cost = [0] * (len(days) + 1)  # cost[i]: cheapest way to cover the first i travel days
        week = month = 0  # first travel index covered by a 7- / 30-day pass that ends on the current day
        for i, day in enumerate(days):
            while days[week] <= day - 7:
                week += 1
            while days[month] <= day - 30:
                month += 1
            cost[i + 1] = min(cost[i] + costs[0], cost[week] + costs[1], cost[month] + costs[2])
        return cost[-1]
