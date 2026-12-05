class Solution:
    def removeDuplicates(self, s: str) -> str:
        stack = []  # the characters that have survived so far
        for c in s:
            if stack and stack[-1] == c:
                stack.pop()  # an adjacent equal pair disappears
            else:
                stack.append(c)
        return "".join(stack)
