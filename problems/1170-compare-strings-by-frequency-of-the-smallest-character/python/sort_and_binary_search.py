class Solution:
    def numSmallerByFrequency(self, queries: List[str], words: List[str]) -> List[int]:
        values = sorted(w.count(min(w)) for w in words)
        # words with a strictly larger f: everything to the right of the upper bound
        return [len(values) - bisect_right(values, q.count(min(q))) for q in queries]
