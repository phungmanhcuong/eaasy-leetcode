class Solution:
    def countWords(self, words1: List[str], words2: List[str]) -> int:
        a, b = Counter(words1), Counter(words2)
        return sum(1 for w, c in a.items() if c == 1 and b[w] == 1)
