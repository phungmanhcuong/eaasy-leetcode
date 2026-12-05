class Solution:
    def subStrHash(self, s: str, power: int, modulo: int, k: int, hashValue: int) -> str:
        n = len(s)
        pk = pow(power, k, modulo)  # the weight of the letter that drops off
        h, best = 0, 0
        for i in range(n - 1, -1, -1):  # slide the window leftwards
            h = (h * power + ord(s[i]) - 96) % modulo  # the new first letter gets power^0
            if i + k < n:
                h = (h - (ord(s[i + k]) - 96) * pk) % modulo
            if i + k <= n and h == hashValue:
                best = i  # scanning leftwards, the last match is the leftmost one
        return s[best : best + k]
