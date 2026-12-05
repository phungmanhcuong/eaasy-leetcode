class Solution:
    def removeStars(self, s: str) -> str:
        stack = []
        for c in s:
            if c == "*":
                stack.pop()  # a star removes the closest letter on its left
            else:
                stack.append(c)
        return "".join(stack)
