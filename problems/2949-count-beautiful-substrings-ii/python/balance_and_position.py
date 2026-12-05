class Solution:
    def beautifulSubstrings(self, s: str, k: int) -> int:
        m = 1
        while m * m % k:
            m += 1  # the vowel count must be a multiple of m
        period = 2 * m  # so the length must be a multiple of 2m
        seen = Counter({(0, 0): 1})  # (balance, index mod 2m) -> how many prefixes (the empty one too)
        balance = count = 0  # balance: vowels minus consonants so far
        for i, c in enumerate(s, start=1):
            balance += 1 if c in "aeiou" else -1
            key = (balance, i % period)
            count += seen[key]  # same balance and a length that is a multiple of 2m
            seen[key] += 1
        return count
