class Solution:
    def largestPathValue(self, colors: str, edges: List[List[int]]) -> int:
        n = len(colors)
        out = defaultdict(list)
        in_degree = [0] * n
        for a, b in edges:
            out[a].append(b)
            in_degree[b] += 1
        best = [[0] * 26 for _ in range(n)]  # best[v][c]: most nodes of colour c on a path ending at v
        queue = deque(v for v in range(n) if in_degree[v] == 0)
        seen = answer = 0
        while queue:
            v = queue.popleft()
            seen += 1
            c = ord(colors[v]) - 97
            best[v][c] += 1  # count v itself
            answer = max(answer, best[v][c])
            for u in out[v]:
                bu = best[u]
                for k, val in enumerate(best[v]):
                    if val > bu[k]:
                        bu[k] = val  # extend the path to u
                in_degree[u] -= 1
                if in_degree[u] == 0:
                    queue.append(u)
        return -1 if seen < n else answer  # some node never freed: there is a cycle
