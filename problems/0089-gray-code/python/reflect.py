class Solution:
    def grayCode(self, n: int) -> List[int]:
        res = [0]  # the code for 0 bits
        for bit in range(n):
            # append the sequence so far in reverse order, with the new highest bit set
            res += [x | (1 << bit) for x in reversed(res)]
        return res
