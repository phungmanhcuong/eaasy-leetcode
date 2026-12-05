class Solution:
    def countVisitedNodes(self, edges: List[int]) -> List[int]:
        n = len(edges)
        ans = [0] * n  # 0 = not known yet
        for start in range(n):
            if ans[start]:
                continue
            path, pos = [], {}  # pos: position of each node on the current walk
            v = start
            while not ans[v] and v not in pos:  # walk until a known node or a repeat
                pos[v] = len(path)
                path.append(v)
                v = edges[v]
            end = len(path)
            if not ans[v]:  # we came back to this walk: the nodes from v on form a cycle
                cycle_start = pos[v]
                for u in path[cycle_start:]:
                    ans[u] = end - cycle_start
                end = cycle_start
            for u in reversed(path[:end]):  # the tail: one more than the next node
                ans[u] = ans[edges[u]] + 1
        return ans
