class Solution:
    def longestValidParentheses(self, s: str) -> int:
        stack = [-1]  # the index just before the current valid stretch
        best = 0
        for i, c in enumerate(s):
            if c == "(":
                stack.append(i)
                continue
            stack.pop()  # match the latest opener (or remove the old boundary)
            if not stack:
                stack.append(i)  # unmatched closer: it is the new boundary
            else:
                best = max(best, i - stack[-1])  # everything after the top is valid
        return best
