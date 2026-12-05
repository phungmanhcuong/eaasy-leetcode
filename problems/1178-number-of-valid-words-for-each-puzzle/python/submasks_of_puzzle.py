class Solution:
    def findNumOfValidWords(self, words: List[str], puzzles: List[str]) -> List[int]:
        count = Counter()  # set of letters (bit mask) -> number of words with it
        for w in words:
            mask = 0
            for c in set(w):
                mask |= 1 << (ord(c) - 97)
            count[mask] += 1
        res = []
        for p in puzzles:
            first = 1 << (ord(p[0]) - 97)
            rest = 0  # the other six letters
            for c in p[1:]:
                rest |= 1 << (ord(c) - 97)
            total = 0
            sub = rest
            while True:  # every subset of the six letters, plus the mandatory first letter
                total += count.get(sub | first, 0)
                if sub == 0:
                    break
                sub = (sub - 1) & rest
            res.append(total)
        return res
