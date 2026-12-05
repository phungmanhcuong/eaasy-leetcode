class Solution:
    def eventualSafeNodes(self, graph: List[List[int]]) -> List[int]:
        state = [0] * len(graph)  # 0 = unvisited, 1 = on the current path (or known unsafe), 2 = safe

        def is_safe(u: int) -> bool:
            if state[u]:
                return state[u] == 2  # state 1 here means: on the path (a cycle) or already found unsafe
            state[u] = 1
            for v in graph[u]:
                if not is_safe(v):
                    return False  # u stays in state 1: unsafe
            state[u] = 2
            return True

        return [u for u in range(len(graph)) if is_safe(u)]
