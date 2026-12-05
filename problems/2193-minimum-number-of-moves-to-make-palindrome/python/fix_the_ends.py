class Solution:
    def minMovesToMakePalindrome(self, s: str) -> int:
        s = list(s)
        moves = 0
        while len(s) > 1:
            n = len(s)
            j = n - 1 - s[::-1].index(s[0])  # the last copy of the first letter
            if j == 0:  # no partner: this letter goes to the middle
                moves += n // 2
                s.pop(0)
            else:
                moves += n - 1 - j  # swap that copy step by step to the end
                s.pop(j)
                s.pop(0)  # both ends now match; drop them
        return moves
