class Solution:
    def findLongestWord(self, s: str, dictionary: List[str]) -> str:
        # longest first; among equal lengths the alphabetically smaller first
        for w in sorted(dictionary, key=lambda w: (-len(w), w)):
            it = iter(s)
            if all(c in it for c in w):
                return w  # the first match in this order is the best
        return ""
