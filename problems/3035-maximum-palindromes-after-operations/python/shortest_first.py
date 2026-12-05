class Solution:
    def maxPalindromesAfterOperations(self, words: List[str]) -> int:
        freq = Counter(c for w in words for c in w)
        pairs = sum(f // 2 for f in freq.values())  # pairs of equal letters, from all words together
        done = 0
        for length in sorted(len(w) for w in words):  # short words need fewer pairs
            if pairs < length // 2:
                break
            pairs -= length // 2  # the middle letter of an odd word can be anything
            done += 1
        return done
