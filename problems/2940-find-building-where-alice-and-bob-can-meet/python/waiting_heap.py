class Solution:
    def leftmostBuildingQueries(self, heights: List[int], queries: List[List[int]]) -> List[int]:
        n = len(heights)
        res = [-1] * len(queries)
        start_at = defaultdict(list)  # queries that start waiting after building b
        for q, (a, b) in enumerate(queries):
            a, b = min(a, b), max(a, b)
            if a == b or heights[a] < heights[b]:
                res[q] = b  # same building, or Alice walks right to Bob's
            else:
                start_at[b].append((heights[a], q))  # need a building taller than heights[a]
        waiting = []
        for j in range(n):
            while waiting and waiting[0][0] < heights[j]:
                res[heapq.heappop(waiting)[1]] = j  # the first taller building to the right
            for item in start_at[j]:
                heapq.heappush(waiting, item)
        return res
