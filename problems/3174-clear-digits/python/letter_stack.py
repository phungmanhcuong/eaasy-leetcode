class Solution:
    def clearDigits(self, s: str) -> str:
        stack = []
        for c in s:
            if c.isdigit():
                stack.pop()  # remove the closest letter to the left
            else:
                stack.append(c)
        return "".join(stack)
