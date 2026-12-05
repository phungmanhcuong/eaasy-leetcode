class Solution:
    def minAnagramLength(self, s: str) -> int:
        n = len(s)
        for length in range(1, n + 1):
            if n % length:
                continue
            first = Counter(s[:length])
            if all(Counter(s[i:i + length]) == first for i in range(length, n, length)):
                return length  # every block is an anagram of the first
        return n
