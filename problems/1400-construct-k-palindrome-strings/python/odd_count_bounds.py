class Solution:
    def canConstruct(self, s: str, k: int) -> bool:
        if k > len(s):
            return False  # every palindrome needs at least one letter
        odd = sum(c % 2 for c in Counter(s).values())
        return odd <= k  # each palindrome can hold at most one letter with an odd count, in its middle
