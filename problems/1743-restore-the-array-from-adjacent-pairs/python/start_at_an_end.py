class Solution:
    def restoreArray(self, adjacentPairs: List[List[int]]) -> List[int]:
        nxt = defaultdict(list)
        for a, b in adjacentPairs:
            nxt[a].append(b)
            nxt[b].append(a)
        start = next(v for v, nb in nxt.items() if len(nb) == 1)  # an end of the array has one neighbour
        res = [start, nxt[start][0]]
        while len(res) < len(adjacentPairs) + 1:
            a, b = nxt[res[-1]]
            res.append(b if a == res[-2] else a)  # not the way we came
        return res
