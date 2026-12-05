class Solution:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        nxt = [[] for _ in range(numCourses)]
        for a, b in prerequisites:
            nxt[b].append(a)
        state = [0] * numCourses  # 0 = not visited, 1 = on the current path, 2 = finished
        finished = []  # courses in the order their search ends

        def visit(c: int) -> bool:
            """False when a cycle is reachable from c."""
            state[c] = 1
            for d in nxt[c]:
                if state[d] == 1 or (state[d] == 0 and not visit(d)):
                    return False
            state[c] = 2
            finished.append(c)  # everything that depends on c has finished before it
            return True

        for c in range(numCourses):
            if state[c] == 0 and not visit(c):
                return []
        return finished[::-1]
