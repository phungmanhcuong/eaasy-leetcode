class Solution:
    def numSpecialEquivGroups(self, words: List[str]) -> int:
        # letters at even positions can be arranged freely among themselves, and likewise the odd ones
        return len({("".join(sorted(w[0::2])), "".join(sorted(w[1::2]))) for w in words})
