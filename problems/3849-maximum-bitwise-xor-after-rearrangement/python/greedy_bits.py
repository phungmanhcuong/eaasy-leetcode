class Solution:
    def maximumXor(self, s: str, t: str) -> str:
        have = [t.count("0"), t.count("1")]
        res = []
        for c in s:
            want = 1 - int(c)  # the bit that gives a 1 here
            if have[want]:
                have[want] -= 1
                res.append("1")
            else:
                have[1 - want] -= 1
                res.append("0")
        return "".join(res)
