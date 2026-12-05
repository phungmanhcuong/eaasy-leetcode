class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        i = len(s) - 1
        while i >= 0 and s[i] == " ":
            i -= 1  # trailing spaces
        end = i
        while i >= 0 and s[i] != " ":
            i -= 1  # the letters of the last word
        return end - i
