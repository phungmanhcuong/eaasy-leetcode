class Solution:
    def calculateScore(self, s: str) -> int:
        open_ = [[] for _ in range(26)]  # unmarked indexes for each letter
        score = 0
        for i, ch in enumerate(s):
            c = ord(ch) - 97
            mirror = open_[25 - c]  # 'a' <-> 'z', 'b' <-> 'y', ...
            if mirror:
                score += i - mirror.pop()  # the closest one to the left
            else:
                open_[c].append(i)
        return score
