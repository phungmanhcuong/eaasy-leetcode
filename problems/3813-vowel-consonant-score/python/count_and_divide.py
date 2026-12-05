class Solution:
    def vowelConsonantScore(self, s: str) -> int:
        v = sum(1 for ch in s if ch in "aeiou")
        c = sum(1 for ch in s if ch.isalpha() and ch not in "aeiou")  # spaces and digits do not count
        return v // c if c else 0
