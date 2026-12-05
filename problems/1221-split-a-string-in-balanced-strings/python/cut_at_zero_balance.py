class Solution:
    def balancedStringSplit(self, s: str) -> int:
        balance = pieces = 0
        for c in s:
            balance += 1 if c == "R" else -1
            if balance == 0:
                pieces += 1  # the earliest possible end of a balanced piece
        return pieces
