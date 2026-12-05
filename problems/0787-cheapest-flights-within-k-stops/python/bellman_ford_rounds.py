class Solution:
    def findCheapestPrice(self, n: int, flights: List[List[int]], src: int, dst: int, k: int) -> int:
        cost = [inf] * n  # cheapest price using at most `round` flights
        cost[src] = 0
        for _ in range(k + 1):  # k stops = k + 1 flights
            nxt = cost[:]  # relax from the previous round only: one more flight, not several
            for u, v, price in flights:
                if cost[u] + price < nxt[v]:
                    nxt[v] = cost[u] + price
            cost = nxt
        return -1 if cost[dst] == inf else cost[dst]
