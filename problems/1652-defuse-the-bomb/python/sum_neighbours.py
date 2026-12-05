class Solution:
    def decrypt(self, code: List[int], k: int) -> List[int]:
        n = len(code)
        if k > 0:  # the next k numbers, wrapping around
            return [sum(code[(i + s) % n] for s in range(1, k + 1)) for i in range(n)]
        return [sum(code[(i - s) % n] for s in range(1, -k + 1)) for i in range(n)]  # the previous |k|
