class Solution:
    def maxNumberOfBalloons(self, text: str) -> int:
        have = Counter(text)
        need = Counter("balloon")  # b:1 a:1 l:2 o:2 n:1
        return min(have[c] // need[c] for c in need)  # the scarcest letter decides
