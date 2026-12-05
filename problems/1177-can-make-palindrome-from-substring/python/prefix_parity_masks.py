class Solution:
    def canMakePaliQueries(self, s: str, queries: List[List[int]]) -> List[bool]:
        prefix = [0]  # bit c of prefix[i]: parity of the count of letter c in s[:i]
        for ch in s:
            prefix.append(prefix[-1] ^ (1 << (ord(ch) - 97)))
        res = []
        for left, right, k in queries:
            odd = bin(prefix[right + 1] ^ prefix[left]).count("1")  # letters with an odd count in the range
            res.append(odd // 2 <= k)  # one replacement pairs up two odd letters; one may stay in the middle
        return res
