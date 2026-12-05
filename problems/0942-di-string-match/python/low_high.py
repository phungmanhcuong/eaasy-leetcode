class Solution:
    def diStringMatch(self, s: str) -> List[int]:
        low, high = 0, len(s)
        perm = []
        for c in s:
            # the smallest remaining number is below everything that can follow; the largest is above
            if c == "I":
                perm.append(low)
                low += 1
            else:
                perm.append(high)
                high -= 1
        return perm + [low]  # low == high: the one number left
