class Solution:
    def removeDuplicateLetters(self, s: str) -> str:
        res = []
        while s:
            left = Counter(s)  # copies of each letter still ahead
            # the smallest letter in the longest prefix that does not use up the last copy of any letter
            best = 0
            for i, c in enumerate(s):
                if c < s[best]:
                    best = i
                left[c] -= 1
                if left[c] == 0:
                    break  # this letter does not occur again: the first result letter is at or before here
            pick = s[best]
            res.append(pick)
            s = s[best + 1:].replace(pick, "")  # continue behind it, without that letter
        return "".join(res)
