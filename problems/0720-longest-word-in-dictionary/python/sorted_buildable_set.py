class Solution:
    def longestWord(self, words: List[str]) -> str:
        buildable = {""}
        best = ""
        for w in sorted(words):  # alphabetical: every prefix comes before the longer word
            if w[:-1] in buildable:
                buildable.add(w)
                if len(w) > len(best):  # strictly longer: among equal lengths the first (smallest) stays
                    best = w
        return best
