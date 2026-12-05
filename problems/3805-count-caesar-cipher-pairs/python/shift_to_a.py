class Solution:
    def countPairs(self, words: List[str]) -> int:
        count = Counter()
        for w in words:
            shift = ord(w[0]) - 97
            count["".join(chr(97 + (ord(c) - 97 - shift) % 26) for c in w)] += 1  # first letter becomes 'a'
        return sum(c * (c - 1) // 2 for c in count.values())
