class Solution:
    def minimizedStringLength(self, s: str) -> int:
        return len(set(s))  # one copy of each letter always stays
