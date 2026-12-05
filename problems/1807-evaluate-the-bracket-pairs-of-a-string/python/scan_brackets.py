class Solution:
    def evaluate(self, s: str, knowledge: List[List[str]]) -> str:
        value = dict(knowledge)
        out, i = [], 0
        while i < len(s):
            if s[i] == "(":
                close = s.index(")", i)
                out.append(value.get(s[i + 1 : close], "?"))  # unknown keys become ?
                i = close + 1
            else:
                out.append(s[i])
                i += 1
        return "".join(out)
