class Solution:
    def processStr(self, s: str, k: int) -> str:
        length = [0]  # length[i]: result length after the first i steps
        for c in s:
            cur = length[-1]
            if c == "*":
                length.append(max(0, cur - 1))
            elif c == "#":
                length.append(cur * 2)
            elif c == "%":
                length.append(cur)
            else:
                length.append(cur + 1)
        if k >= length[-1]:
            return "."
        for i in range(len(s) - 1, -1, -1):  # undo the steps one by one
            c = s[i]
            if c == "#":
                if k >= length[i]:
                    k -= length[i]  # the copy matches the first half
            elif c == "%":
                k = length[i] - 1 - k  # mirror the position
            elif c != "*" and k == length[i]:
                return c  # this step added exactly that letter
        return "."
