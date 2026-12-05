class Solution:
    def maxFreqSum(self, s: str) -> int:
        count = Counter(s)
        vowel = max((v for c, v in count.items() if c in "aeiou"), default=0)
        consonant = max((v for c, v in count.items() if c not in "aeiou"), default=0)
        return vowel + consonant
