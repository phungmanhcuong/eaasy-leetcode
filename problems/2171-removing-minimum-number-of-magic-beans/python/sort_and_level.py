class Solution:
    def minimumRemoval(self, beans: List[int]) -> int:
        b = sorted(beans)
        n = len(b)
        keep = max(x * (n - i) for i, x in enumerate(b))  # bags i.. are cut to b[i]; smaller ones emptied
        return sum(b) - keep
