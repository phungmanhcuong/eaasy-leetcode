class Solution:
    def longestValidParentheses(self, s: str) -> int:
        n = len(s)
        length = [0] * n  # length[i]: length of the longest valid part that ends exactly at i
        for i in range(1, n):
            if s[i] != ")":
                continue  # nothing valid ends with an opener
            partner = i - length[i - 1] - 1  # where the "(" for this ")" would have to be
            if partner >= 0 and s[partner] == "(":
                # inner part + the new pair + the valid part that ends just before the partner
                length[i] = length[i - 1] + 2 + (length[partner - 1] if partner > 0 else 0)
        return max(length, default=0)
