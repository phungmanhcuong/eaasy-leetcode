class Solution:
    def numSplits(self, s: str) -> int:
        right = Counter(s)  # letters still on the right side
        left = set()
        good = 0
        for ch in s[:-1]:  # move one letter at a time from right to left
            left.add(ch)
            right[ch] -= 1
            if right[ch] == 0:
                del right[ch]
            good += len(left) == len(right)
        return good
