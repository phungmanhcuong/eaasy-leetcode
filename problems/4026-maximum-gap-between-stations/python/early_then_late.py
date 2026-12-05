class Solution:
    def maximumGap(self, skill: str, station: str) -> int:
        n, m = len(skill), len(station)
        early, j = [0] * n, 0  # station of worker i when everyone is placed as early as possible
        for i in range(n):
            while station[j] != skill[i]:
                j += 1
            early[i] = j
            j += 1
        late, j = [0] * n, m - 1  # ... as late as possible
        for i in range(n - 1, -1, -1):
            while station[j] != skill[i]:
                j -= 1
            late[i] = j
            j -= 1
        return max((late[i] - early[i - 1] for i in range(1, n)), default=0)  # early before the gap, late after it
