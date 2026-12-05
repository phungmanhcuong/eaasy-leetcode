class Solution:
    def findComplement(self, num: int) -> int:
        mask = (1 << num.bit_length()) - 1  # as many ones as num has bits
        return num ^ mask  # XOR with 1 flips a bit; the leading zeros are left alone
