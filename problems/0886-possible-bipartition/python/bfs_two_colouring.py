class Solution:
    def possibleBipartition(self, n: int, dislikes: List[List[int]]) -> bool:
        adj = [[] for _ in range(n + 1)]
        for a, b in dislikes:
            adj[a].append(b)
            adj[b].append(a)
        group = [0] * (n + 1)  # 0: not assigned; 1 and -1: the two groups
        for start in range(1, n + 1):
            if group[start]:
                continue
            group[start] = 1
            queue = deque([start])
            while queue:
                u = queue.popleft()
                for v in adj[u]:
                    if group[v] == 0:
                        group[v] = -group[u]  # someone u dislikes must go to the other group
                        queue.append(v)
                    elif group[v] == group[u]:
                        return False
        return True
