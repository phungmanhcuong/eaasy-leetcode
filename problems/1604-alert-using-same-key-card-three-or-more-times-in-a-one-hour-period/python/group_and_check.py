class Solution:
    def alertNames(self, keyName: List[str], keyTime: List[str]) -> List[str]:
        times = defaultdict(list)  # name -> uses in minutes after midnight
        for name, t in zip(keyName, keyTime):
            times[name].append(int(t[:2]) * 60 + int(t[3:]))
        alerted = []
        for name, ts in times.items():
            ts.sort()
            if any(ts[i] - ts[i - 2] <= 60 for i in range(2, len(ts))):  # three uses within one hour
                alerted.append(name)
        return sorted(alerted)
