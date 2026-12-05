class Solution:
    def beautifulSubstrings(self, s: str, k: int) -> int:
        count = 0
        for i in range(len(s)):
            vowels = 0
            for j in range(i, len(s)):
                vowels += s[j] in "aeiou"
                consonants = j - i + 1 - vowels
                if vowels == consonants and vowels * consonants % k == 0:
                    count += 1
        return count
