class Solution:
    def makeGood(self, s: str) -> str:
        stack = []
        for c in s:
            if stack and stack[-1] != c and stack[-1].lower() == c.lower():
                stack.pop()  # the same letter in the other case: they cancel
            else:
                stack.append(c)
        return "".join(stack)
