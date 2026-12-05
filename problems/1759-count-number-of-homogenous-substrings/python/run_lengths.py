class Solution:
    def countHomogenous(self, s: str) -> int:
        total = run = 0
        for i, c in enumerate(s):
            run = run + 1 if i and c == s[i - 1] else 1
            total += run  # one-letter substrings ending here: lengths 1 .. run
        return total % 1_000_000_007
