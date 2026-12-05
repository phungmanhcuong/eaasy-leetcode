class Solution:
    def putMarbles(self, weights: List[int], k: int) -> int:
        cuts = sorted(a + b for a, b in zip(weights, weights[1:]))  # the cost each possible cut adds
        return sum(cuts[len(cuts) - 1 - i] - cuts[i] for i in range(k - 1))  # biggest k - 1 minus smallest k - 1
