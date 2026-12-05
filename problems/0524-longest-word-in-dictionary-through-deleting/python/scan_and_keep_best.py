class Solution:
    def findLongestWord(self, s: str, dictionary: List[str]) -> str:
        def is_subsequence(w: str) -> bool:
            """Is w a subsequence of s? (problem 392)"""
            it = iter(s)
            return all(c in it for c in w)  # each `in` consumes the iterator up to the match

        best = ""
        for w in dictionary:
            # only words that would beat the current best need the subsequence test
            if (len(w), best) > (len(best), w) and is_subsequence(w):
                best = w
        return best
