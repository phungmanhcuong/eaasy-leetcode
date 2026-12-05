class Solution:
    def restoreIpAddresses(self, s: str) -> List[str]:
        def valid(part: str) -> bool:
            return (len(part) == 1 or part[0] != "0") and int(part) <= 255

        n = len(s)
        res = []
        # the parts are s[:a], s[a:b], s[b:c], s[c:]
        for a in range(1, min(4, n)):
            for b in range(a + 1, min(a + 4, n)):
                for c in range(b + 1, min(b + 4, n)):
                    if n - c > 3:
                        continue
                    parts = [s[:a], s[a:b], s[b:c], s[c:]]
                    if all(valid(p) for p in parts):
                        res.append(".".join(parts))
        return res
