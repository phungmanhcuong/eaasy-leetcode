class Solution:
    def wordCount(self, startWords: List[str], targetWords: List[str]) -> int:
        def mask(w: str) -> int:
            return sum(1 << (ord(c) - 97) for c in w)  # letters never repeat in a word

        starts = {mask(w) for w in startWords}
        count = 0
        for t in targetWords:
            m = mask(t)
            if any(m ^ (1 << (ord(c) - 97)) in starts for c in t):  # t without this letter is a start word
                count += 1
        return count
