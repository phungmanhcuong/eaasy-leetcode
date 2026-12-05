class Solution:
    def longestCycle(self, edges: List[int]) -> int:
        stamp = [0] * len(edges)  # the global step at which each node was first reached (0 = not yet)
        time, best = 1, -1
        for s in range(len(edges)):
            if stamp[s]:
                continue
            walk_start, v = time, s  # stamps from this walk are >= walk_start
            while v != -1 and not stamp[v]:
                stamp[v] = time
                time += 1
                v = edges[v]
            if v != -1 and stamp[v] >= walk_start:  # we met our own walk: a new cycle
                best = max(best, time - stamp[v])
        return best
