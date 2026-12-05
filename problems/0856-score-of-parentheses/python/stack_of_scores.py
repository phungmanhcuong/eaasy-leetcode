class Solution:
    def scoreOfParentheses(self, s: str) -> int:
        stack = [0]  # one running score per open level; the outermost first
        for c in s:
            if c == "(":
                stack.append(0)  # a new group starts with an empty inside
            else:
                inner = stack.pop()
                stack[-1] += max(2 * inner, 1)  # "()" is 1, "(A)" is 2 * A; add to the surrounding level
        return stack[0]
