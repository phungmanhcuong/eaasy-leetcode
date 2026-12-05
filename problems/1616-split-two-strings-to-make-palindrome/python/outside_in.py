class Solution:
    def checkPalindromeFormation(self, a: str, b: str) -> bool:
        def is_palindrome(s: str, i: int, j: int) -> bool:
            part = s[i : j + 1]
            return part == part[::-1]

        def works(a: str, b: str) -> bool:
            """Can a's prefix + b's suffix be a palindrome?"""
            i, j = 0, len(b) - 1
            while i < j and a[i] == b[j]:
                i += 1  # a's start mirrors b's end
                j -= 1
            # the part in between comes wholly from a or wholly from b
            return is_palindrome(a, i, j) or is_palindrome(b, i, j)

        return works(a, b) or works(b, a)
