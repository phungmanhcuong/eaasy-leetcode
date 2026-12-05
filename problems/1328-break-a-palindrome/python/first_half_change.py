class Solution:
    def breakPalindrome(self, palindrome: str) -> str:
        n = len(palindrome)
        if n == 1:
            return ""  # any single letter is a palindrome
        for i in range(n // 2):  # the middle letter of an odd length cannot break it
            if palindrome[i] != "a":
                return palindrome[:i] + "a" + palindrome[i + 1 :]  # the earliest letter we can make smaller
        return palindrome[:-1] + "b"  # all a's: the smallest damage is at the very end
