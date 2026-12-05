class Solution:
    def uniqueLetterString(self, s: str) -> int:
        last = defaultdict(lambda: -1)  # last index of each letter
        before = defaultdict(lambda: -1)  # the index before that
        total = current = 0  # current: sum of unique-letter counts over the substrings ending here
        for i, c in enumerate(s):
            # substrings starting after `last` gain this letter as unique: + (i - last)
            # substrings starting in (before, last] lose it as unique: - (last - before)
            current += (i - last[c]) - (last[c] - before[c])
            total += current
            before[c], last[c] = last[c], i
        return total
