class Solution:
    def isIsomorphic(self, s: str, t: str) -> bool:
        # replace each character by the index of its first occurrence: "paper" -> [0, 1, 0, 3, 4]
        return [s.index(c) for c in s] == [t.index(c) for c in t]
