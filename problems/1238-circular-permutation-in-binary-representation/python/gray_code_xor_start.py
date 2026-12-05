class Solution:
    def circularPermutation(self, n: int, start: int) -> List[int]:
        # the Gray code sequence starts at 0; XOR with start moves it to start, keeping one-bit steps
        return [(i ^ (i >> 1)) ^ start for i in range(1 << n)]
