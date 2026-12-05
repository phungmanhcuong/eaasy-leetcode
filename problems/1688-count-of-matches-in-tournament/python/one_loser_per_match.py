class Solution:
    def numberOfMatches(self, n: int) -> int:
        return n - 1  # each match knocks out one team; everyone but the winner is knocked out
