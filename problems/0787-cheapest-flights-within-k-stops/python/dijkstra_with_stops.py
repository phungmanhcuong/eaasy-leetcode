class Solution:
    def findCheapestPrice(self, n: int, flights: List[List[int]], src: int, dst: int, k: int) -> int:
        adj = defaultdict(list)
        for u, v, price in flights:
            adj[u].append((v, price))
        fewest = [inf] * n  # fewest flights with which each city has been popped so far
        heap = [(0, src, 0)]  # (cost, city, flights used)
        while heap:
            cost, city, used = heappop(heap)
            if city == dst:
                return cost  # popped in order of cost: the first arrival is the cheapest
            if used >= fewest[city]:
                continue  # reached before, cheaper or equal and with no more flights: nothing new
            fewest[city] = used
            if used == k + 1:
                continue  # no flights left
            for nxt, price in adj[city]:
                heappush(heap, (cost + price, nxt, used + 1))
        return -1
