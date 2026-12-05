class Solution:
    def finalString(self, s: str) -> str:
        dq = deque()
        reversed_now = False
        for c in s:
            if c == "i":
                reversed_now = not reversed_now  # no real reversal, just a flag
            elif reversed_now:
                dq.appendleft(c)  # while reversed, the "end" is the front
            else:
                dq.append(c)
        return "".join(reversed(dq) if reversed_now else dq)
