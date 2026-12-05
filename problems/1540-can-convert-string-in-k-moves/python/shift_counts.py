class Solution:
    def canConvertString(self, s: str, t: str, k: int) -> bool:
        if len(s) != len(t):
            return False
        used = [0] * 26  # how many positions already took each shift
        for a, b in zip(s, t):
            d = (ord(b) - ord(a)) % 26  # shift needed here
            if d:
                if d + 26 * used[d] > k:  # the next free move that shifts by d
                    return False
                used[d] += 1
        return True
