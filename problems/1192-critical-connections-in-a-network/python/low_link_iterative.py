class Solution:
    def criticalConnections(self, n: int, connections: List[List[int]]) -> List[List[int]]:
        adjacent = [[] for _ in range(n)]  # (neighbour, edge id)
        for edge_id, (a, b) in enumerate(connections):
            adjacent[a].append((b, edge_id))
            adjacent[b].append((a, edge_id))
        disc = [0] * n  # discovery time, 0 = not visited
        low = [0] * n  # earliest discovery time reachable using at most one back edge
        cursor = [0] * n  # next neighbour to examine at each vertex
        bridges = []
        timer = 1
        disc[0] = low[0] = timer
        stack = [(0, -1)]  # (vertex, id of the edge used to enter it)
        while stack:
            u, via = stack[-1]
            if cursor[u] < len(adjacent[u]):
                v, edge_id = adjacent[u][cursor[u]]
                cursor[u] += 1
                if edge_id == via:
                    continue  # do not go back along the edge we came by
                if disc[v] == 0:
                    timer += 1
                    disc[v] = low[v] = timer
                    stack.append((v, edge_id))
                else:
                    low[u] = min(low[u], disc[v])  # a back edge
            else:
                stack.pop()  # u is finished: report to its parent
                if stack:
                    p = stack[-1][0]
                    low[p] = min(low[p], low[u])
                    if low[u] > disc[p]:
                        bridges.append([p, u])  # nothing below u reaches p or above without this edge
        return bridges
