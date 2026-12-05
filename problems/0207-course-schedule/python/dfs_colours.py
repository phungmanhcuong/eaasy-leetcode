class Solution:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:
        nxt = [[] for _ in range(numCourses)]
        for a, b in prerequisites:
            nxt[b].append(a)
        state = [0] * numCourses  # 0 = not visited, 1 = on the current path, 2 = finished

        def has_cycle(c: int) -> bool:
            state[c] = 1
            for d in nxt[c]:
                if state[d] == 1:
                    return True  # an edge back to a course on the current path closes a cycle
                if state[d] == 0 and has_cycle(d):
                    return True
            state[c] = 2  # everything reachable from c is cycle-free
            return False

        return not any(state[c] == 0 and has_cycle(c) for c in range(numCourses))
