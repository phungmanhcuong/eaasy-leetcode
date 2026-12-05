class Solution:
    def countKConstraintSubstrings(self, s: str, k: int) -> int:
        count = [0, 0]  # zeros and ones in the window
        left = total = 0
        for right, c in enumerate(s):
            count[int(c)] += 1
            while count[0] > k and count[1] > k:  # both too many: shrink
                count[int(s[left])] -= 1
                left += 1
            total += right - left + 1  # every start from left to right works
        return total
