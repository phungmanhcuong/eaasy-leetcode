class Solution:
    def isValid(self, word: str) -> bool:
        if len(word) < 3 or not word.isalnum():
            return False  # too short, or a character that is not a letter or digit
        letters = [c for c in word if c.isalpha()]
        vowel = any(c in "aeiouAEIOU" for c in letters)
        consonant = any(c not in "aeiouAEIOU" for c in letters)
        return vowel and consonant
