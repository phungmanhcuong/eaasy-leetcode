class Solution:
    def lengthAfterTransformations(self, s: str, t: int) -> int:
        mod = 1_000_000_007
        count = [0] * 26
        for c in s:
            count[ord(c) - 97] += 1
        for _ in range(t):
            z = count[25]
            count = [z] + count[:25]  # every letter moves one up; z becomes the new 'a'...
            count[1] = (count[1] + z) % mod  # ...and also a 'b'
        return sum(count) % mod
