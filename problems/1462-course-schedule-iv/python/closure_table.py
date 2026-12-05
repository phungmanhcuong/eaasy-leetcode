class Solution:
    def checkIfPrerequisite(self, numCourses: int, prerequisites: List[List[int]], queries: List[List[int]]) -> List[bool]:
        n = numCourses
        reach = [[False] * n for _ in range(n)]  # reach[a][b]: a must be taken before b
        for a, b in prerequisites:
            reach[a][b] = True
        for mid in range(n):  # allow paths through course `mid`
            for a in range(n):
                if reach[a][mid]:
                    for b in range(n):
                        if reach[mid][b]:
                            reach[a][b] = True  # a before mid, mid before b
        return [reach[a][b] for a, b in queries]
