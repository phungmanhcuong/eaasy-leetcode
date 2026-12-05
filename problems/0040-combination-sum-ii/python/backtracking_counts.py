class Solution:
    def combinationSum2(self, candidates: List[int], target: int) -> List[List[int]]:
        counts = sorted(Counter(candidates).items())  # (distinct value, how many copies exist)
        res = []
        cur = []

        def build(idx: int, remaining: int) -> None:
            """Decide for the distinct value at index idx how many copies to take: 0 .. its count."""
            if remaining == 0:
                res.append(cur[:])
                return
            if idx == len(counts) or counts[idx][0] > remaining:
                return
            value, limit = counts[idx]
            build(idx + 1, remaining)  # take none of this value
            taken = 0
            while taken < limit and remaining >= value:
                cur.append(value)
                remaining -= value
                taken += 1
                build(idx + 1, remaining)  # take `taken` copies
            del cur[len(cur) - taken:]

        build(0, target)
        return res
