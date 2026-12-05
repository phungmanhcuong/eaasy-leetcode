class Solution:
    def makeFancyString(self, s: str) -> str:
        out = []
        for c in s:
            if len(out) >= 2 and out[-1] == out[-2] == c:
                continue  # a third one in a row: delete it
            out.append(c)
        return "".join(out)
