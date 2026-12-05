class Solution:
    def reorganizeString(self, s: str) -> str:
        n = len(s)
        count = Counter(s)
        if max(count.values()) > (n + 1) // 2:
            return ""  # more copies than there are non-adjacent positions
        # all letters, most frequent first, copies of a letter together
        ordered = [c for c, k in count.most_common() for _ in range(k)]
        res = [""] * n
        res[0::2] = ordered[:(n + 1) // 2]  # even positions first ...
        res[1::2] = ordered[(n + 1) // 2:]  # ... then the odd ones
        return "".join(res)
