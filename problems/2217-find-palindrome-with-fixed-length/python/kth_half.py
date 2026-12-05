class Solution:
    def kthPalindrome(self, queries: List[int], intLength: int) -> List[int]:
        half = (intLength + 1) // 2  # the digits that decide the palindrome
        start = 10 ** (half - 1)
        res = []
        for k in queries:
            first = start + k - 1  # the k-th half in increasing order
            if first >= 10 * start:
                res.append(-1)  # there are only 9 * start halves
                continue
            s = str(first)
            res.append(int(s + (s[-2::-1] if intLength % 2 else s[::-1])))  # mirror; share the middle if odd
        return res
