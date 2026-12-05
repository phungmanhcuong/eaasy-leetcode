class Solution:
    def uniqueLetterString(self, s: str) -> int:
        positions = defaultdict(list)  # letter -> its indices in increasing order
        for i, c in enumerate(s):
            positions[c].append(i)
        total = 0
        for where in positions.values():
            padded = [-1] + where + [len(s)]  # sentinels for "no previous" and "no next"
            for k in range(1, len(padded) - 1):
                # substrings in which this copy is the only one: start in (prev, i], end in [i, next)
                total += (padded[k] - padded[k - 1]) * (padded[k + 1] - padded[k])
        return total
