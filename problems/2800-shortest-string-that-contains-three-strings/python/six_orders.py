class Solution:
    def minimumString(self, a: str, b: str, c: str) -> str:
        def merge(x: str, y: str) -> str:
            if y in x:
                return x
            for k in range(min(len(x), len(y)), -1, -1):
                if x.endswith(y[:k]):
                    return x + y[k:]  # overlap the longest possible part
            return x + y

        options = [merge(merge(p, q), r) for p, q, r in permutations((a, b, c))]
        return min(options, key=lambda t: (len(t), t))  # shorter first, then alphabetically smaller
