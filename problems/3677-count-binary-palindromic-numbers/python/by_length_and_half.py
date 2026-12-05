class Solution:
    def countBinaryPalindromes(self, n: int) -> int:
        if n == 0:
            return 1  # just 0
        length = n.bit_length()
        count = 1 + sum(1 << ((l + 1) // 2 - 1) for l in range(1, length))  # 0, then all shorter lengths
        half = (length + 1) // 2
        prefix = n >> (length - half)  # n's own first half
        count += prefix - (1 << (half - 1))  # smaller halves give palindromes below n
        s = bin(prefix)[2:]
        mirrored = int(s + (s[:-1] if length % 2 else s)[::-1], 2)
        return count + (mirrored <= n)  # the palindrome from n's own half
