class Solution:
    def smallestNumber(self, n: int) -> int:
        return (1 << n.bit_length()) - 1  # as many 1s as n has bits
