class Solution:
    def allPathsSourceTarget(self, graph: List[List[int]]) -> List[List[int]]:
        target = len(graph) - 1
        res = []
        path = [0]

        def walk(node: int) -> None:
            if node == target:
                res.append(path[:])  # copy: the shared path keeps changing
                return
            for nxt in graph[node]:
                path.append(nxt)
                walk(nxt)
                path.pop()  # undo before trying the next edge

        walk(0)
        return res
