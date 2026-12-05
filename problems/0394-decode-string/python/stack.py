class Solution:
    def decodeString(self, s: str) -> str:
        stack = []  # (text built before the open bracket, its repeat count)
        cur = []  # pieces of the current level
        num = 0
        for c in s:
            if c.isdigit():
                num = num * 10 + int(c)
            elif c == "[":
                stack.append((cur, num))  # set the outer text aside and start the inner one
                cur, num = [], 0
            elif c == "]":
                outer, times = stack.pop()
                outer.append("".join(cur) * times)
                cur = outer  # continue the outer level with the repeated text appended
            else:
                cur.append(c)
        return "".join(cur)
