class Solution:
    def minimumCost(self, source: str, target: str, original: List[str], changed: List[str],
                    cost: List[int]) -> int:
        ids = {}  # each distinct rule string gets a number
        for w in original + changed:
            ids.setdefault(w, len(ids))
        s = len(ids)
        d = [[0 if i == j else inf for j in range(s)] for i in range(s)]  # cheapest string i -> string j
        for a, b, c in zip(original, changed, cost):
            d[ids[a]][ids[b]] = min(d[ids[a]][ids[b]], c)
        for k in range(s):
            dk = d[k]
            for i in range(s):
                dik = d[i][k]
                if dik == inf:
                    continue
                di = d[i]
                for j in range(s):
                    if dik + dk[j] < di[j]:
                        di[j] = dik + dk[j]
        lengths = sorted({len(w) for w in original})
        n = len(source)
        best = [0] + [inf] * n  # best[i]: cheapest cost for the first i letters
        for i in range(n):
            if best[i] == inf:
                continue
            if source[i] == target[i]:
                best[i + 1] = min(best[i + 1], best[i])  # this letter already matches
            for length in lengths:  # convert the piece source[i:i+length]
                if i + length > n:
                    break
                a, b = ids.get(source[i:i + length]), ids.get(target[i:i + length])
                if a is not None and b is not None and d[a][b] < inf:
                    best[i + length] = min(best[i + length], best[i] + d[a][b])
        return -1 if best[n] == inf else best[n]
