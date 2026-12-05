class Solution:
    def maximumLength(self, s: str) -> int:
        runs = defaultdict(list)  # letter -> lengths of its runs
        for letter, group in groupby(s):
            runs[letter].append(len(list(group)))
        best = 0
        for lengths in runs.values():
            a, b, c = (sorted(lengths, reverse=True) + [0, 0])[:3]  # the 3 longest runs
            # three copies inside a; two inside a and one inside b; one in each of a, b, c
            best = max(best, a - 2, min(a - 1, b), c)
        return best if best > 0 else -1
