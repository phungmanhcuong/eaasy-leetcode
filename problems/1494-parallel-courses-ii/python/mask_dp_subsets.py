class Solution:
    def minNumberOfSemesters(self, n: int, relations: List[List[int]], k: int) -> int:
        needs = [0] * n  # needs[c]: bitmask of courses that must come before course c
        for a, b in relations:
            needs[b - 1] |= 1 << (a - 1)
        full = (1 << n) - 1
        semesters = [inf] * (1 << n)  # fewest semesters to have taken exactly this set
        semesters[0] = 0
        for taken in range(full):
            if semesters[taken] == inf:
                continue
            ready = 0  # courses not taken yet whose prerequisites are all done
            for c in range(n):
                if not taken >> c & 1 and needs[c] & taken == needs[c]:
                    ready |= 1 << c
            if ready.bit_count() <= k:
                picks = [ready]  # taking everything that is ready is always at least as good
            else:
                picks = []
                pick = ready
                while pick:  # every subset of the ready courses ...
                    if pick.bit_count() == k:  # ... with exactly k of them: a full load is always best
                        picks.append(pick)
                    pick = (pick - 1) & ready
            for pick in picks:
                nxt = taken | pick
                semesters[nxt] = min(semesters[nxt], semesters[taken] + 1)
        return semesters[full]
