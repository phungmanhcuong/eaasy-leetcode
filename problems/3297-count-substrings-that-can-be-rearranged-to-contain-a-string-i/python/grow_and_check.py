class Solution:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        need = Counter(word2)
        n = len(word1)
        total = 0
        for i in range(n):
            have = Counter()
            missing = len(need)  # letter types where we still have too few
            for j in range(i, n):
                c = word1[j]
                have[c] += 1
                if have[c] == need[c]:
                    missing -= 1
                if missing == 0:
                    total += n - j  # this end and every later end work
                    break
        return total
