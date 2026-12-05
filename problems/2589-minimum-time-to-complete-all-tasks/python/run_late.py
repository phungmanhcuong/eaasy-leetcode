class Solution:
    def findMinimumTime(self, tasks: List[List[int]]) -> int:
        on = [False] * 2001  # seconds when the computer runs
        total = 0
        for start, end, duration in sorted(tasks, key=lambda t: t[1]):  # earliest deadline first
            need = duration - sum(on[start : end + 1])  # seconds already running can be shared
            s = end
            while need > 0:  # switch on the latest free seconds
                if not on[s]:
                    on[s] = True
                    need -= 1
                    total += 1
                s -= 1
        return total
