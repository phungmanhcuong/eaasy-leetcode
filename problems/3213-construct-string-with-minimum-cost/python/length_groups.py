class Solution:
    def minimumCost(self, target: str, words: List[str], costs: List[int]) -> int:
        by_length = defaultdict(dict)  # length -> word -> cheapest cost
        for w, c in zip(words, costs):
            by_length[len(w)][w] = min(c, by_length[len(w)].get(w, inf))
        lengths = sorted(by_length)  # few different lengths
        n = len(target)
        best = [0] + [inf] * n  # best[i]: cheapest cost for target[:i]
        for i in range(n):
            if best[i] == inf:
                continue
            for length in lengths:
                if i + length > n:
                    break
                c = by_length[length].get(target[i:i + length])
                if c is not None and best[i] + c < best[i + length]:
                    best[i + length] = best[i] + c
        return -1 if best[n] == inf else best[n]
