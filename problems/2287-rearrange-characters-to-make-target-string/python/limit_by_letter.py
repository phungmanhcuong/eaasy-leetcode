class Solution:
    def rearrangeCharacters(self, s: str, target: str) -> int:
        have, need = Counter(s), Counter(target)
        return min(have[c] // k for c, k in need.items())  # the scarcest letter decides
