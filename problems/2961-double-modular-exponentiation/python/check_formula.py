class Solution:
    def getGoodIndices(self, variables: List[List[int]], target: int) -> List[int]:
        # ((a^b mod 10)^c) mod m, with Python's built-in modular power
        return [i for i, (a, b, c, m) in enumerate(variables) if pow(pow(a, b, 10), c, m) == target]
