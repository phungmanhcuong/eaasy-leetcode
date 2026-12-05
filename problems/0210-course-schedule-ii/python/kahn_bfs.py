class Solution:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        nxt = [[] for _ in range(numCourses)]
        open_count = [0] * numCourses  # prerequisites not taken yet
        for a, b in prerequisites:
            nxt[b].append(a)
            open_count[a] += 1
        order = [c for c in range(numCourses) if open_count[c] == 0]  # doubles as the queue
        for c in order:  # the list grows while it is being read
            for d in nxt[c]:
                open_count[d] -= 1
                if open_count[d] == 0:
                    order.append(d)
        return order if len(order) == numCourses else []  # fewer than all: the rest lies on a cycle
