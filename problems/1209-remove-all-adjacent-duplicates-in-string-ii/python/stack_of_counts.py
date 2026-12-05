class Solution:
    def removeDuplicates(self, s: str, k: int) -> str:
        stack = []  # [character, run length]
        for c in s:
            if stack and stack[-1][0] == c:
                stack[-1][1] += 1
                if stack[-1][1] == k:
                    stack.pop()  # the whole group disappears
            else:
                stack.append([c, 1])
        return "".join(c * count for c, count in stack)
