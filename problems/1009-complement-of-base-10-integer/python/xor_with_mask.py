class Solution:
    def bitwiseComplement(self, n: int) -> int:
        mask = 1  # ones over the whole length of n; zero has one digit
        while mask < n:
            mask = mask << 1 | 1
        return n ^ mask
