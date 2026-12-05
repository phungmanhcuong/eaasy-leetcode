class Solution:
    def maxTargetNodes(self, edges1: List[List[int]], edges2: List[List[int]]) -> List[int]:
        def colours(edges):
            """Two-colouring of a tree: neighbours get different colours."""
            n = len(edges) + 1
            adj = defaultdict(list)
            for a, b in edges:
                adj[a].append(b)
                adj[b].append(a)
            colour = [-1] * n
            colour[0] = 0
            queue = deque([0])
            while queue:
                v = queue.popleft()
                for u in adj[v]:
                    if colour[u] == -1:
                        colour[u] = 1 - colour[v]
                        queue.append(u)
            return colour

        c1, c2 = colours(edges1), colours(edges2)
        count1 = Counter(c1)
        best2 = max(Counter(c2).values())  # pick the side of tree 2 that ends up at even distance
        return [count1[c] + best2 for c in c1]  # same colour = even distance in tree 1
