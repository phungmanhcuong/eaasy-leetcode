class Solution:
    def findSubstring(self, s: str, words: List[str]) -> List[int]:
        res = []
        length, count, n = len(words[0]), len(words), len(s)
        need = Counter(words)
        # the text can be cut into words in `length` ways; handle each cut with its own sliding window
        for offset in range(length):
            have = Counter()
            used = 0  # words currently in the window
            left = offset
            for right in range(offset, n - length + 1, length):
                w = s[right:right + length]
                if w not in need:
                    have.clear()  # no window can contain this word: restart after it
                    used = 0
                    left = right + length
                    continue
                have[w] += 1
                used += 1
                while have[w] > need[w]:  # too many copies of w: drop words from the left
                    have[s[left:left + length]] -= 1
                    used -= 1
                    left += length
                if used == count:
                    res.append(left)
        return res
