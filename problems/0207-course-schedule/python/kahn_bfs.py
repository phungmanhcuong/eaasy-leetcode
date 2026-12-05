class Solution:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:
        nxt = [[] for _ in range(numCourses)]  # nxt[b]: courses that become possible after b
        open_count = [0] * numCourses  # number of prerequisites not taken yet
        for a, b in prerequisites:
            nxt[b].append(a)  # b must come before a
            open_count[a] += 1
        ready = [c for c in range(numCourses) if open_count[c] == 0]
        taken = 0
        while ready:
            c = ready.pop()
            taken += 1
            for d in nxt[c]:
                open_count[d] -= 1
                if open_count[d] == 0:
                    ready.append(d)  # its last prerequisite has just been taken
        return taken == numCourses  # courses on a cycle never become ready
