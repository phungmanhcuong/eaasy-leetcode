class Solution:
    def processQueries(self, queries: List[int], m: int) -> List[int]:
        p = list(range(1, m + 1))
        res = []
        for q in queries:
            pos = p.index(q)
            res.append(pos)
            p.insert(0, p.pop(pos))  # move it to the front
        return res
