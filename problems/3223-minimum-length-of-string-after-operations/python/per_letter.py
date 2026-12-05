class Solution:
    def minimumLength(self, s: str) -> int:
        # remove pairs until 1 copy (odd count) or 2 copies (even count) stay
        return sum(1 if c % 2 else 2 for c in Counter(s).values())
