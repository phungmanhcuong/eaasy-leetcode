class Solution:
    def wonderfulSubstrings(self, word: str) -> int:
        seen = [0] * 1024  # how many prefixes had each parity mask
        seen[0] = 1  # the empty prefix
        mask = count = 0
        for c in word:
            mask ^= 1 << (ord(c) - 97)  # flip this letter's parity
            count += seen[mask]  # every letter even in between
            count += sum(seen[mask ^ (1 << b)] for b in range(10))  # exactly one letter odd
            seen[mask] += 1
        return count
