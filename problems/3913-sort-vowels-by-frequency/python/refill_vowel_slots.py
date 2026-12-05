class Solution:
    def sortVowels(self, s: str) -> str:
        count, first = Counter(), {}
        for i, c in enumerate(s):
            if c in "aeiou":
                count[c] += 1
                first.setdefault(c, i)
        order = sorted(count, key=lambda v: (-count[v], first[v]))  # most frequent first, then first seen
        fill = iter("".join(v * count[v] for v in order))
        return "".join(next(fill) if c in "aeiou" else c for c in s)  # only vowel positions change
