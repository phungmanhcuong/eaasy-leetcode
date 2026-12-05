class Solution:
    def processQueries(self, c: int, connections: List[List[int]], queries: List[List[int]]) -> List[int]:
        parent = list(range(c + 1))

        def find(v: int) -> int:
            while parent[v] != v:
                parent[v] = parent[parent[v]]
                v = parent[v]
            return v

        for a, b in connections:
            parent[find(a)] = find(b)
        grid = defaultdict(list)  # root -> station ids, smallest first (already in order)
        for s in range(1, c + 1):
            grid[find(s)].append(s)
        offline = [False] * (c + 1)
        res = []
        for kind, x in queries:
            if kind == 2:
                offline[x] = True  # the heap is cleaned up lazily
                continue
            if not offline[x]:
                res.append(x)  # it handles the check itself
                continue
            heap = grid[find(x)]
            while heap and offline[heap[0]]:
                heapq.heappop(heap)  # offline for good: drop it
            res.append(heap[0] if heap else -1)
        return res
