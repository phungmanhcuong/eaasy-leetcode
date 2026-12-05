class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        count = defaultdict(int)
        max_count = 0  # highest count of one letter seen in any window so far
        left = 0
        for right, c in enumerate(s):
            count[c] += 1
            if count[c] > max_count:
                max_count = count[c]
            # the window needs (length - count of its most frequent letter) changes
            if right - left + 1 - max_count > k:
                count[s[left]] -= 1  # too many: slide, keeping the window's size
                left += 1
        return len(s) - left  # the window never shrinks: its final size is the best size found
