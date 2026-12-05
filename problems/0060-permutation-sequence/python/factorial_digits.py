class Solution:
    def getPermutation(self, n: int, k: int) -> str:
        digits = list(range(1, n + 1))  # the digits not used yet, in ascending order
        k -= 1  # count from 0: the first permutation is number 0
        res = []
        block = math.factorial(n)
        for left in range(n, 0, -1):
            block //= left  # (left - 1)! arrangements share one first digit
            idx, k = divmod(k, block)  # whole blocks before the wanted one; position inside the block
            res.append(str(digits.pop(idx)))
        return "".join(res)
