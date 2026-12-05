class Solution:
    def longestSubstring(self, s: str, k: int) -> int:
        best = 0
        for target in range(1, len(set(s)) + 1):  # windows with exactly `target` distinct letters
            count = defaultdict(int)
            enough = 0  # letters in the window with count >= k
            left = 0
            for right, c in enumerate(s):
                count[c] += 1
                if count[c] == k:
                    enough += 1
                while len(count) > target:  # too many kinds of letters: shrink
                    d = s[left]
                    if count[d] == k:
                        enough -= 1
                    count[d] -= 1
                    if count[d] == 0:
                        del count[d]
                    left += 1
                if len(count) == target and enough == target:
                    best = max(best, right - left + 1)
        return best
