class Solution:
    def freqAlphabets(self, s: str) -> str:
        out = []
        i = 0
        while i < len(s):
            if i + 2 < len(s) and s[i + 2] == "#":
                code = int(s[i : i + 2])  # "10#" .. "26#": j .. z
                i += 3
            else:
                code = int(s[i])  # "1" .. "9": a .. i
                i += 1
            out.append(chr(ord("a") + code - 1))
        return "".join(out)
