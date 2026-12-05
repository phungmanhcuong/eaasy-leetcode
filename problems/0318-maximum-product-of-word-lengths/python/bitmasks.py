class Solution:
    def maxProduct(self, words: List[str]) -> int:
        masks = []  # bit k is set when the word contains the k-th letter
        for w in words:
            m = 0
            for c in set(w):
                m |= 1 << (ord(c) - 97)
            masks.append(m)
        best = 0
        for i in range(len(words)):
            for j in range(i + 1, len(words)):
                if masks[i] & masks[j] == 0:  # no common letter
                    best = max(best, len(words[i]) * len(words[j]))
        return best
