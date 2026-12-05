class Solution:
    def calcEquation(self, equations: List[List[str]], values: List[float], queries: List[List[str]]) -> List[float]:
        graph = defaultdict(dict)  # graph[a][b] = a / b
        for (a, b), value in zip(equations, values):
            graph[a][b] = value
            graph[b][a] = 1.0 / value

        def search(src: str, dst: str) -> float:
            if src not in graph or dst not in graph:
                return -1.0
            value = {src: 1.0}  # value[x] = src / x for every node reached
            queue = deque([src])
            while queue:
                x = queue.popleft()
                if x == dst:
                    return value[x]
                for y, w in graph[x].items():
                    if y not in value:
                        value[y] = value[x] * w  # src / y = (src / x) * (x / y)
                        queue.append(y)
            return -1.0

        return [search(c, d) for c, d in queries]
