class Solution:
    def reverseParentheses(self, s: str) -> str:
        stack = []
        current = []  # the text of the innermost open group
        for c in s:
            if c == "(":
                stack.append(current)  # suspend the outer group
                current = []
            elif c == ")":
                current.reverse()  # the group is complete: reverse it
                outer = stack.pop()
                outer.extend(current)  # and continue the outer group with it
                current = outer
            else:
                current.append(c)
        return "".join(current)
