class Solution:
    def maximumRequests(self, n: int, requests: List[List[int]]) -> int:
        best = 0
        for mask in range(1 << len(requests)):
            size = mask.bit_count()
            if size <= best:
                continue  # cannot beat the best anyway
            change = [0] * n  # people moving in minus people moving out
            for i, (src, dst) in enumerate(requests):
                if mask >> i & 1:
                    change[src] -= 1
                    change[dst] += 1
            if not any(change):
                best = size
        return best
