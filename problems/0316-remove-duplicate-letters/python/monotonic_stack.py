class Solution:
    def removeDuplicateLetters(self, s: str) -> str:
        last = {c: i for i, c in enumerate(s)}  # last index of each letter
        stack = []  # the result so far
        used = set()
        for i, c in enumerate(s):
            if c in used:
                continue  # its position in the result is already settled
            # a larger letter on top that occurs again later is better placed after c
            while stack and stack[-1] > c and last[stack[-1]] > i:
                used.remove(stack.pop())
            stack.append(c)
            used.add(c)
        return "".join(stack)
