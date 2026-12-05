class Solution:
    def allPathsSourceTarget(self, graph: List[List[int]]) -> List[List[int]]:
        target = len(graph) - 1
        res = []
        queue = deque([[0]])
        while queue:
            path = queue.popleft()
            if path[-1] == target:
                res.append(path)
                continue
            for nxt in graph[path[-1]]:
                queue.append(path + [nxt])  # every partial path is its own list
        return res
