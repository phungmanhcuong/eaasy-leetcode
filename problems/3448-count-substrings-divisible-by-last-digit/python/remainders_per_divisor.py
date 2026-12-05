class Solution:
    def countSubstrings(self, s: str) -> int:
        count = [None] + [[0] * d for d in range(1, 10)]  # count[d][r]: substrings ending here, value mod d = r
        total = 0
        for ch in s:
            c = int(ch)
            for d in range(1, 10):
                nxt = [0] * d
                for r, k in enumerate(count[d]):
                    nxt[(r * 10 + c) % d] += k  # extend every substring by this digit
                nxt[c % d] += 1  # the substring made of this digit alone
                count[d] = nxt
            if c:
                total += count[c][0]  # divisible by its last digit
        return total
