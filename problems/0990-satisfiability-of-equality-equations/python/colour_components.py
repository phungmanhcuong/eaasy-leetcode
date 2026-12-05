class Solution:
    def equationsPossible(self, equations: List[str]) -> bool:
        graph = defaultdict(list)
        for eq in equations:
            if eq[1] == "=":
                graph[eq[0]].append(eq[3])
                graph[eq[3]].append(eq[0])
        colour = {}  # variable -> component label
        for start in "abcdefghijklmnopqrstuvwxyz":
            if start in colour:
                continue
            colour[start] = start
            stack = [start]
            while stack:
                u = stack.pop()
                for v in graph[u]:
                    if v not in colour:
                        colour[v] = start
                        stack.append(v)
        return all(colour[eq[0]] != colour[eq[3]] for eq in equations if eq[1] == "!")
