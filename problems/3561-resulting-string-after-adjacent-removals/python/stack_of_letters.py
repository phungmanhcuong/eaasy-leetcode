class Solution:
    def resultingString(self, s: str) -> str:
        stack = []
        for c in s:
            if stack and abs(ord(stack[-1]) - ord(c)) in (1, 25):  # neighbours in the alphabet, 'a' and 'z' too
                stack.pop()
            else:
                stack.append(c)
        return "".join(stack)
