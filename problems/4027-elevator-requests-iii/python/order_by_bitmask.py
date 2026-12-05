class Solution:
    def elevatorRequests(self, n: int, start: int, requests: List[List[int]]) -> int:
        r = len(requests)
        arrival = [a for a, _ in requests]
        floor = [f for _, f in requests]
        full = (1 << r) - 1
        earliest = [[inf] * r for _ in range(1 << r)]  # all requests in mask done, standing at last's floor
        for j in range(r):
            earliest[1 << j][j] = max(abs(start - floor[j]), arrival[j])
        for mask in range(1, full + 1):
            row = earliest[mask]
            for last in range(r):
                t = row[last]
                if t == inf:
                    continue
                for j in range(r):
                    if mask >> j & 1:
                        continue
                    done = max(t + abs(floor[last] - floor[j]), arrival[j])  # wait there if it has not arrived yet
                    nxt = earliest[mask | 1 << j]
                    if done < nxt[j]:
                        nxt[j] = done
        return min(earliest[full])
