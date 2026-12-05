class Solution:
    def minimumLengthEncoding(self, words: List[str]) -> int:
        needed = set(words)  # duplicates collapse here
        for w in words:
            for i in range(1, len(w)):
                needed.discard(w[i:])  # a proper suffix of w is covered by w
        return sum(len(w) + 1 for w in needed)  # each remaining word and its '#'
