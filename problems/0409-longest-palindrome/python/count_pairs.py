class Solution:
    def longestPalindrome(self, s: str) -> int:
        length = sum(c // 2 * 2 for c in Counter(s).values())  # every pair goes to mirrored positions
        return length + 1 if length < len(s) else length  # a letter left over can sit in the centre
