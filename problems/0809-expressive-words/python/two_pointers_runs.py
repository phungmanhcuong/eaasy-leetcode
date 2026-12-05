class Solution:
    def expressiveWords(self, s: str, words: List[str]) -> int:
        def stretchy(w: str) -> bool:
            i = j = 0
            while i < len(s) and j < len(w):
                c = s[i]
                if w[j] != c:
                    return False
                i2 = i
                while i2 < len(s) and s[i2] == c:
                    i2 += 1  # the run of c in s
                j2 = j
                while j2 < len(w) and w[j2] == c:
                    j2 += 1  # the run of c in the word
                big, small = i2 - i, j2 - j
                # equal runs are fine; otherwise the word's run must be shorter and s's run at least 3
                if big != small and (big < small or big < 3):
                    return False
                i, j = i2, j2
            return i == len(s) and j == len(w)  # both strings must be used up

        return sum(stretchy(w) for w in words)
