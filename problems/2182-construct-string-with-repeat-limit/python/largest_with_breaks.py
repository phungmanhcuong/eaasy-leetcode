class Solution:
    def repeatLimitedString(self, s: str, repeatLimit: int) -> str:
        count = [0] * 26
        for c in s:
            count[ord(c) - 97] += 1
        out = []
        c = 25
        while c >= 0:
            if count[c] == 0:
                c -= 1
                continue
            take = min(count[c], repeatLimit)  # as many as allowed in a row
            out.append(chr(97 + c) * take)
            count[c] -= take
            if count[c] == 0:
                continue
            b = c - 1  # the limit is hit: we need one smaller letter as a break
            while b >= 0 and count[b] == 0:
                b -= 1
            if b < 0:
                break  # no break left: the remaining copies cannot be used
            out.append(chr(97 + b))
            count[b] -= 1
        return "".join(out)
