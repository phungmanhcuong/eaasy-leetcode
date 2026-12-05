class Solution:
    def mostPopularCreator(self, creators: List[str], ids: List[str], views: List[int]) -> List[List[str]]:
        total = Counter()
        best = {}  # creator -> (minus views, id) of their best video
        for c, i, v in zip(creators, ids, views):
            total[c] += v
            best[c] = min(best.get(c, (1, "")), (-v, i)) if c in best else (-v, i)  # more views, then smaller id
        top = max(total.values())
        return [[c, best[c][1]] for c in total if total[c] == top]
