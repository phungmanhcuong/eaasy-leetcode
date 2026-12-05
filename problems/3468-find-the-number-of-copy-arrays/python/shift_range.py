class Solution:
    def countArrays(self, original: List[int], bounds: List[List[int]]) -> int:
        lo = max(u - o for o, (u, _) in zip(original, bounds))  # the shift must keep copy[i] in range
        hi = min(v - o for o, (_, v) in zip(original, bounds))
        return max(0, hi - lo + 1)
