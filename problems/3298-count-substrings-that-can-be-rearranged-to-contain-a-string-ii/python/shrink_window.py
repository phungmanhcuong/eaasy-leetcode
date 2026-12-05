class Solution:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        need = Counter(word2)  # how many more of each letter the window needs (can go below 0)
        missing = len(need)  # letter types where the window has too few
        total = left = 0
        for c in word1:
            need[c] -= 1
            if need[c] == 0:
                missing -= 1
            while missing == 0:  # still good without word1[left]?
                d = word1[left]
                if need[d] == 0:
                    missing += 1
                need[d] += 1
                left += 1
            total += left  # starts 0..left-1 all give good substrings ending here
        return total
