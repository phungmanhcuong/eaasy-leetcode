class Solution:
    def maximumDetonation(self, bombs: List[List[int]]) -> int:
        n = len(bombs)
        reach = [[j for j in range(n) if j != i
                  and (xi - bombs[j][0]) ** 2 + (yi - bombs[j][1]) ** 2 <= ri * ri]
                 for i, (xi, yi, ri) in enumerate(bombs)]  # i sets off j
        best = 0
        for s in range(n):
            seen = {s}
            queue = deque([s])
            while queue:
                for j in reach[queue.popleft()]:
                    if j not in seen:
                        seen.add(j)
                        queue.append(j)
            best = max(best, len(seen))
        return best
