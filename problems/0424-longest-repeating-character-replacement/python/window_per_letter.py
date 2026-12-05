class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        best = 0
        for target in set(s):  # make the window all `target`
            others = 0  # letters in the window that would have to be changed
            left = 0
            for right, c in enumerate(s):
                if c != target:
                    others += 1
                while others > k:
                    if s[left] != target:
                        others -= 1
                    left += 1
                if right - left + 1 > best:
                    best = right - left + 1
        return best
