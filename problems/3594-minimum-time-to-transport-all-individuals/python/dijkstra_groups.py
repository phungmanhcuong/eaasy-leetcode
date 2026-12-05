class Solution:
    def minTime(self, n: int, k: int, m: int, time: List[int], mul: List[float]) -> float:
        full = (1 << n) - 1
        slowest = [0] * (1 << n)  # the largest time in each group
        for g in range(1, full + 1):
            low = (g & -g).bit_length() - 1
            slowest[g] = max(slowest[g & (g - 1)], time[low])
        best = {(full, 0, True): 0.0}  # (people still at the base, stage, boat at the base?)
        heap = [(0.0, full, 0, True)]
        while heap:
            t, base, stage, boat_home = heapq.heappop(heap)
            if t > best.get((base, stage, boat_home), inf):
                continue
            if base == 0:
                return t  # everyone has crossed
            moves = []
            if boat_home:
                g = base
                while g:  # a group leaves the base
                    if bin(g).count("1") <= k:
                        d = slowest[g] * mul[stage]
                        moves.append((t + d, base & ~g, (stage + int(d)) % m, False))
                    g = (g - 1) & base
            else:
                for p in range(n):  # one person brings the boat back
                    if not base >> p & 1:
                        d = time[p] * mul[stage]
                        moves.append((t + d, base | 1 << p, (stage + int(d)) % m, True))
            for nt, nb, ns, home in moves:
                if nt < best.get((nb, ns, home), inf):
                    best[(nb, ns, home)] = nt
                    heapq.heappush(heap, (nt, nb, ns, home))
        return -1.0
