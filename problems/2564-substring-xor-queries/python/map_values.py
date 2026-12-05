class Solution:
    def substringXorQueries(self, s: str, queries: List[List[int]]) -> List[List[int]]:
        first = {}  # value -> its shortest, leftmost substring
        n = len(s)
        for i in range(n):
            if s[i] == "0":
                first.setdefault(0, [i, i])  # "0" is the only way to write 0 without extra zeros
                continue
            value = 0
            for j in range(i, min(n, i + 30)):  # values fit in 30 bits
                value = value * 2 + int(s[j])
                first.setdefault(value, [i, j])
        return [first.get(a ^ b, [-1, -1]) for a, b in queries]  # val ^ first = second means val = first ^ second
