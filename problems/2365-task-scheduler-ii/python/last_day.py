class Solution:
    def taskSchedulerII(self, tasks: List[int], space: int) -> int:
        last = {}  # task type -> the day it last ran
        day = 0
        for t in tasks:
            day += 1  # the next day...
            if t in last:
                day = max(day, last[t] + space + 1)  # ...unless this type needs more rest
            last[t] = day
        return day
