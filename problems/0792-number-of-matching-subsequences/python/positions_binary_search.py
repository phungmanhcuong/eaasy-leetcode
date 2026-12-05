class Solution:
    def numMatchingSubseq(self, s: str, words: List[str]) -> int:
        positions = defaultdict(list)  # letter -> increasing indices of that letter in s
        for i, c in enumerate(s):
            positions[c].append(i)

        def is_subsequence(word: str) -> bool:
            start = 0  # the next letter must be found at an index >= start
            for c in word:
                where = positions[c]
                idx = bisect_left(where, start)
                if idx == len(where):
                    return False
                start = where[idx] + 1
            return True

        return sum(is_subsequence(w) for w in words)
