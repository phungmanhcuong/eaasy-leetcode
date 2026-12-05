class Solution:
    def robotWithString(self, s: str) -> str:
        n = len(s)
        min_after = [chr(ord("z") + 1)] * (n + 1)  # the smallest letter in s[i:]
        for i in range(n - 1, -1, -1):
            min_after[i] = min(s[i], min_after[i + 1])
        stack, out = [], []  # stack: the robot's string t
        for i, c in enumerate(s):
            stack.append(c)
            while stack and stack[-1] <= min_after[i + 1]:
                out.append(stack.pop())  # nothing smaller can come later
        return "".join(out)
