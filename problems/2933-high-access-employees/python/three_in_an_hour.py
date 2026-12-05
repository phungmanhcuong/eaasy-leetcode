class Solution:
    def findHighAccessEmployees(self, access_times: List[List[str]]) -> List[str]:
        times = defaultdict(list)  # employee -> minutes since midnight
        for name, t in access_times:
            times[name].append(int(t[:2]) * 60 + int(t[2:]))
        res = []
        for name, t in times.items():
            t.sort()
            if any(t[i + 2] - t[i] < 60 for i in range(len(t) - 2)):  # 3 accesses within the same hour
                res.append(name)
        return res
