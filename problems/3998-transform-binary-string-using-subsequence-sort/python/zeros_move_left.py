class Solution:
    def transformStr(self, s: str, strs: List[str]) -> List[bool]:
        n = len(s)
        zeros_s = list(accumulate((c == "0" for c in s), initial=0))  # 0s in s[:i]
        ones_s = n - zeros_s[n]
        res = []
        for t in strs:
            need_ones = ones_s - t.count("1")  # how many ? must become 1
            marks = t.count("?")
            if need_ones < 0 or need_ones > marks:
                res.append(False)
                continue
            zeros_from_marks = marks - need_ones  # the first ones become 0, the last ones 1
            zeros = marks_seen = 0
            ok = True
            for i, c in enumerate(t):
                if c == "0":
                    zeros += 1
                elif c == "?":
                    if marks_seen < zeros_from_marks:
                        zeros += 1
                    marks_seen += 1
                if zeros < zeros_s[i + 1]:
                    ok = False  # 0s can only have moved left
                    break
            res.append(ok)
        return res
