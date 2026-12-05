class Solution:
    def canTransform(self, start: str, result: str) -> bool:
        n = len(start)
        i = j = 0
        while True:
            while i < n and start[i] == "X":
                i += 1  # next piece of start
            while j < n and result[j] == "X":
                j += 1  # next piece of result
            if i == n or j == n:
                return i == n and j == n  # both must run out of pieces together
            piece = start[i]
            if piece != result[j]:
                return False  # the order of the pieces never changes
            if piece == "L" and i < j:
                return False  # L can only move left
            if piece == "R" and i > j:
                return False  # R can only move right
            i += 1
            j += 1
