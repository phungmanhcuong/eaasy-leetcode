class Solution:
    def grayCode(self, n: int) -> List[int]:
        res = [0]  # the code for 0 bits
        for bit in range(n):
            # append the sequence so far in reverse order, with the new highest bit set
            for i in range(len(res) - 1, -1, -1):
                res.append(res[i] | (1 << bit))  # no temporary list
        return res
