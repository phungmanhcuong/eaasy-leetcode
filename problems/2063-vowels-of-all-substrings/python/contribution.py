class Solution:
    def countVowels(self, word: str) -> int:
        n = len(word)
        # a vowel at i is in (i + 1) * (n - i) substrings: start in 0..i, end in i..n-1
        return sum((i + 1) * (n - i) for i, c in enumerate(word) if c in "aeiou")
