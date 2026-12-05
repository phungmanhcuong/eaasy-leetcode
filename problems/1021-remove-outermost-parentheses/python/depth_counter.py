class Solution:
    def removeOuterParentheses(self, s: str) -> str:
        out = []
        depth = 0
        for c in s:
            if c == "(":
                if depth > 0:
                    out.append(c)  # not the bracket that opens a primitive part
                depth += 1
            else:
                depth -= 1
                if depth > 0:
                    out.append(c)  # not the bracket that closes a primitive part
        return "".join(out)
