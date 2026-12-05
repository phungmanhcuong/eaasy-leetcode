class Solution:
    def minSessions(self, tasks: List[int], sessionTime: int) -> int:
        n = len(tasks)
        best = [(inf, inf)] * (1 << n)  # (fewest sessions, least time in the last one) per set of finished tasks
        best[0] = (1, 0)
        for mask in range(1 << n):
            if best[mask][0] == inf:
                continue
            sessions, used = best[mask]
            for t in range(n):
                if not mask >> t & 1:
                    if used + tasks[t] <= sessionTime:
                        cand = (sessions, used + tasks[t])
                    else:
                        cand = (sessions + 1, tasks[t])  # does not fit: start a new session with this task
                    nxt = mask | 1 << t
                    if cand < best[nxt]:
                        best[nxt] = cand
        return best[-1][0]
