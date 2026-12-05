class Solution:
    def decodeAtIndex(self, s: str, k: int) -> str:
        size = 0  # length of the decoded string so far
        for c in s:
            size = size * int(c) if c.isdigit() else size + 1
        for c in reversed(s):
            k %= size  # inside a repeated block the position only matters modulo the block length
            if k == 0 and c.isalpha():
                return c  # the last character of the current decoded prefix
            if c.isdigit():
                size //= int(c)  # undo the repetition
            else:
                size -= 1  # undo the appended letter
        return ""
