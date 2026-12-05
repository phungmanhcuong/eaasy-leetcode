class Solution:
    def reverseParentheses(self, s: str) -> str:
        partner = {}
        open_positions = []
        for i, c in enumerate(s):
            if c == "(":
                open_positions.append(i)
            elif c == ")":
                j = open_positions.pop()
                partner[i], partner[j] = j, i
        out = []
        i, direction = 0, 1
        while i < len(s):
            if s[i] in "()":
                i = partner[i]  # enter the group at its other end
                direction = -direction  # and read it the other way
            else:
                out.append(s[i])
            i += direction
        return "".join(out)
