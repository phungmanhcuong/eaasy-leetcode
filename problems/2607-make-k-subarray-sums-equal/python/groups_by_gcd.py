class Solution:
    def makeSubKSumEqual(self, arr: List[int], k: int) -> int:
        g = gcd(len(arr), k)  # indexes that must be equal: those with the same remainder mod g
        ops = 0
        for start in range(g):
            group = sorted(arr[start::g])
            median = group[len(group) // 2]  # the cheapest common value
            ops += sum(abs(x - median) for x in group)
        return ops
