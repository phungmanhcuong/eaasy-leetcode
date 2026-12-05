class Solution:
    def sortString(self, s: str) -> str:
        count = Counter(s)
        letters = sorted(count)
        out = []
        while len(out) < len(s):
            for c in letters + letters[::-1]:  # going up, then going down: each letter once per pass
                if count[c]:
                    out.append(c)
                    count[c] -= 1
        return "".join(out)
