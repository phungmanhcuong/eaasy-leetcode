class Solution:
    def exclusiveTime(self, n: int, logs: List[str]) -> List[int]:
        res = [0] * n
        stack = []  # ids of the functions that are open; the top one is running
        prev = 0  # the moment from which the function on top has been running
        for log in logs:
            fid, kind, stamp = log.split(":")
            time = int(stamp)
            if kind == "start":
                if stack:
                    res[stack[-1]] += time - prev  # the caller ran until just before this moment
                stack.append(int(fid))
                prev = time
            else:
                res[stack.pop()] += time - prev + 1  # an end stamp includes its whole time unit
                prev = time + 1  # the caller resumes at the next unit
        return res
