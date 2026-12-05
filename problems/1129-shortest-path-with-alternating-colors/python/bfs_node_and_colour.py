class Solution:
    def shortestAlternatingPaths(self, n: int, redEdges: List[List[int]], blueEdges: List[List[int]]) -> List[int]:
        nxt = [[[] for _ in range(n)] for _ in range(2)]  # nxt[colour][u]: targets of u's edges of that colour
        for u, v in redEdges:
            nxt[0][u].append(v)
        for u, v in blueEdges:
            nxt[1][u].append(v)
        # dist[(u, c)]: shortest alternating path to u whose last edge has colour c
        dist = {(0, 0): 0, (0, 1): 0}  # at the start either colour may come first
        queue = deque(dist)
        while queue:
            u, last = queue.popleft()
            colour = 1 - last  # the next edge must have the other colour
            for v in nxt[colour][u]:
                if (v, colour) not in dist:
                    dist[v, colour] = dist[u, last] + 1
                    queue.append((v, colour))
        return [min(dist.get((u, 0), inf), dist.get((u, 1), inf)) if (u, 0) in dist or (u, 1) in dist else -1 for u in range(n)]
