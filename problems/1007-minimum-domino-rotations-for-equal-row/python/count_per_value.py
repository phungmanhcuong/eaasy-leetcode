class Solution:
    def minDominoRotations(self, tops: List[int], bottoms: List[int]) -> int:
        n = len(tops)
        on_top, on_bottom = Counter(tops), Counter(bottoms)
        on_both = Counter(t for t, b in zip(tops, bottoms) if t == b)  # the value on both halves
        for v in range(1, 7):
            if on_top[v] + on_bottom[v] - on_both[v] == n:  # every domino carries v
                return n - max(on_top[v], on_bottom[v])  # complete the row that already has more of it
        return -1
