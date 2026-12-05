class Solution:
    def countWordOccurrences(self, chunks: List[str], queries: List[str]) -> List[int]:
        s = "".join(chunks)
        n = len(s)

        def part_of_word(i: int) -> bool:
            c = s[i]
            if c.isalpha():
                return True
            return c == "-" and 0 < i < n - 1 and s[i - 1].isalpha() and s[i + 1].isalpha()  # a joiner hyphen

        count = Counter()
        start = -1  # start of the current word, or -1
        for i in range(n + 1):
            part = i < n and part_of_word(i)
            if part and start < 0:
                start = i
            elif not part and start >= 0:
                count[s[start:i]] += 1  # a word just ended
                start = -1
        return [count[q] for q in queries]
