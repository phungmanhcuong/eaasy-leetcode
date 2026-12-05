class Solution:
    def sortVowels(self, s: str) -> str:
        vowels = set("aeiouAEIOU")
        found = iter(sorted(c for c in s if c in vowels))  # by character code: uppercase first
        return "".join(next(found) if c in vowels else c for c in s)  # vowel slots get the sorted vowels
