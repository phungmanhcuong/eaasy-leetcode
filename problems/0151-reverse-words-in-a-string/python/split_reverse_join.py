class Solution:
    def reverseWords(self, s: str) -> str:
        return " ".join(reversed(s.split()))  # split() without arguments drops every run of spaces
