class Solution:
    def minimumPartition(self, s: str, k: int) -> int:
        pieces, value = 1, 0  # value: the current piece's value
        for c in s:
            d = int(c)
            if d > k:
                return -1  # even a single digit is too big
            if value * 10 + d > k:
                pieces, value = pieces + 1, d  # this digit starts a new piece
            else:
                value = value * 10 + d
        return pieces
