class Solution:
    def repeatedStringMatch(self, a: str, b: str) -> int:
        count = -(-len(b) // len(a))  # fewest copies with total length >= len(b)
        if b in a * count:
            return count
        if b in a * (count + 1):  # b may start late in the first copy and need one more
            return count + 1
        return -1
