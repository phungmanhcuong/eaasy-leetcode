class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> List[str]:
        @cache
        def sentences(start: int) -> List[str]:
            """Every way to write s[start:] as dictionary words separated by spaces."""
            if start == len(s):
                return [""]  # one way to write nothing
            res = []
            for w in wordDict:
                if s.startswith(w, start):
                    for rest in sentences(start + len(w)):
                        res.append(w + " " + rest if rest else w)
            return res

        return sentences(0)
