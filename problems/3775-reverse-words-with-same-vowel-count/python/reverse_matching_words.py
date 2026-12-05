class Solution:
    def reverseWords(self, s: str) -> str:
        words = s.split(" ")
        vowels = lambda w: sum(1 for c in w if c in "aeiou")
        target = vowels(words[0])
        return " ".join([words[0]] + [w[::-1] if vowels(w) == target else w for w in words[1:]])
