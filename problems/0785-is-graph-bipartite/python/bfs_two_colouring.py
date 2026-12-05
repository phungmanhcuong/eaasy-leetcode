class Solution:
    def isBipartite(self, graph: List[List[int]]) -> bool:
        colour = [0] * len(graph)  # 0: not coloured yet; 1 and -1: the two sides
        for start in range(len(graph)):
            if colour[start]:
                continue
            colour[start] = 1  # every component is coloured separately
            queue = deque([start])
            while queue:
                u = queue.popleft()
                for v in graph[u]:
                    if colour[v] == 0:
                        colour[v] = -colour[u]
                        queue.append(v)
                    elif colour[v] == colour[u]:
                        return False  # an edge inside one side: an odd cycle
        return True
