class Solution:
    def isBipartite(self, graph: List[List[int]]) -> bool:
        parent = list(range(len(graph)))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for u, neighbours in enumerate(graph):
            for v in neighbours:
                if find(u) == find(v):
                    return False  # u would have to be on the same side as its own neighbour
                parent[find(v)] = find(neighbours[0])  # all neighbours of u are on the side opposite to u
        return True
