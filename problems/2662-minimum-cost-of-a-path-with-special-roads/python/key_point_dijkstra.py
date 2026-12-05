class Solution:
    def minimumCost(self, start: List[int], target: List[int], specialRoads: List[List[int]]) -> int:
        def walk(a, b) -> int:
            return abs(a[0] - b[0]) + abs(a[1] - b[1])  # ordinary moves cost the Manhattan distance

        roads = specialRoads
        best = walk(start, target)  # straight walk
        dist = [walk(start, r[:2]) + r[4] for r in roads]  # cheapest way to stand at the end of road i
        heap = [(d, i) for i, d in enumerate(dist)]
        heapq.heapify(heap)
        done = [False] * len(roads)
        while heap:
            d, u = heapq.heappop(heap)
            if done[u] or d > dist[u]:
                continue
            done[u] = True
            end = roads[u][2:4]
            best = min(best, d + walk(end, target))
            for i, r in enumerate(roads):
                via = d + walk(end, r[:2]) + r[4]
                if via < dist[i]:
                    dist[i] = via
                    heapq.heappush(heap, (via, i))
        return best
