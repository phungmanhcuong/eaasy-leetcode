class Solution:
    def minLength(self, s: str) -> int:
        stack = []
        for c in s:
            if stack and stack[-1] + c in ("AB", "CD"):
                stack.pop()  # "AB" or "CD" disappears
            else:
                stack.append(c)
        return len(stack)
