class Solution:
    def minimizeConcatenatedLength(self, words: List[str]) -> int:
        best = {(words[0][0], words[0][-1]): len(words[0])}  # (first, last) letter -> shortest length
        for w in words[1:]:
            nxt = {}
            for (f, l), length in best.items():
                right = length + len(w) - (l == w[0])  # word on the right
                left = length + len(w) - (w[-1] == f)  # word on the left
                for key, val in (((f, w[-1]), right), ((w[0], l), left)):
                    if val < nxt.get(key, inf):
                        nxt[key] = val
            best = nxt
        return min(best.values())
