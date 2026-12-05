class Solution:
    def beautifulArray(self, n: int) -> List[int]:
        cur = [1]
        while len(cur) < n:
            # odd images first, even images second; values above n are dropped
            cur = [2 * x - 1 for x in cur if 2 * x - 1 <= n] + [2 * x for x in cur if 2 * x <= n]
        return cur
