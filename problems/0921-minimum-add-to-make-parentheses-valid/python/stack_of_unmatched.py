class Solution:
    def minAddToMakeValid(self, s: str) -> int:
        stack = []
        for c in s:
            if c == ")" and stack and stack[-1] == "(":
                stack.pop()  # a matched pair disappears
            else:
                stack.append(c)
        return len(stack)  # each unmatched bracket needs one partner
