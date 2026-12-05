class Solution:
    def longestBeautifulSubstring(self, word: str) -> int:
        best = 0
        length = kinds = 1  # current run that never goes backwards; different vowels in it
        for prev, c in zip(word, word[1:]):
            if c < prev:  # went backwards in a < e < i < o < u: start a new run here
                length = kinds = 1
            else:
                length += 1
                kinds += c > prev  # moved on to the next vowel
            if kinds == 5:
                best = max(best, length)
        return best
