class Solution:
    def makeSimilar(self, nums: List[int], target: List[int]) -> int:
        total = 0
        for parity in (0, 1):  # a step never changes parity, so odd pairs with odd
            a = sorted(x for x in nums if x % 2 == parity)
            b = sorted(x for x in target if x % 2 == parity)
            total += sum(abs(x - y) for x, y in zip(a, b))
        return total // 4  # one step closes 2 of a gap going up and 2 going down
