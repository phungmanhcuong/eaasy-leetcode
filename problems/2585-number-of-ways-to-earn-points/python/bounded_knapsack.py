class Solution:
    def waysToReachTarget(self, target: int, types: List[List[int]]) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * target  # ways[t]: ways to score exactly t with the types so far
        for count, marks in types:
            nxt = [0] * (target + 1)
            for t in range(target + 1):
                for used in range(min(count, t // marks) + 1):  # solve `used` of this type
                    nxt[t] += ways[t - used * marks]
                nxt[t] %= mod
            ways = nxt
        return ways[target]
