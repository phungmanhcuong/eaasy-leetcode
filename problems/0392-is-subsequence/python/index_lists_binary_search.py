class Solution:
    def isSubsequence(self, s: str, t: str) -> bool:
        positions = defaultdict(list)  # letter -> increasing indices where it occurs in t (built once per t)
        for j, c in enumerate(t):
            positions[c].append(j)
        start = 0  # the next match must be at an index >= start
        for c in s:
            places = positions.get(c, [])
            k = bisect_left(places, start)  # first occurrence at or after start
            if k == len(places):
                return False  # the letter does not occur again
            start = places[k] + 1
        return True
