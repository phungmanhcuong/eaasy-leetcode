class Solution:
    def isValid(self, s: str) -> bool:
        stack = []
        for ch in s:
            if ch == "c":
                if stack[-2:] != ["a", "b"]:
                    return False  # a c must close an "ab" that is directly below it
                del stack[-2:]  # "abc" disappears
            else:
                stack.append(ch)
        return not stack
