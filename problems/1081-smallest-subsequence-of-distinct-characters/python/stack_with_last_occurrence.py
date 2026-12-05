class Solution:
    def smallestSubsequence(self, s: str) -> str:
        last = {c: i for i, c in enumerate(s)}  # last index of every letter
        stack = []
        on_stack = set()
        for i, c in enumerate(s):
            if c in on_stack:
                continue  # already placed, and earlier is better
            while stack and stack[-1] > c and last[stack[-1]] > i:
                on_stack.remove(stack.pop())  # a larger letter that can still be taken later
            stack.append(c)
            on_stack.add(c)
        return "".join(stack)
