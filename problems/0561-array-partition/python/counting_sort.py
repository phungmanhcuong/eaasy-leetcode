class Solution:
    def arrayPairSum(self, nums: List[int]) -> int:
        offset = 10000  # values lie in [-10^4, 10^4]
        count = [0] * (2 * offset + 1)
        for x in nums:
            count[x + offset] += 1
        total = 0
        position = 0  # index, in sorted order, of the next element
        for v, c in enumerate(count):
            if c:
                # of the c copies at sorted positions position .. position + c - 1, those at even positions are taken
                taken = (c + 1) // 2 if position % 2 == 0 else c // 2
                total += taken * (v - offset)
                position += c
        return total
