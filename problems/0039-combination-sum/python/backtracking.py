class Solution:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
        candidates.sort()  # sorted: once a candidate is too large, all later ones are too
        res = []
        cur = []

        def build(start: int, remaining: int) -> None:
            if remaining == 0:
                res.append(cur[:])  # copy: cur keeps changing
                return
            for i in range(start, len(candidates)):
                if candidates[i] > remaining:
                    break
                cur.append(candidates[i])
                build(i, remaining - candidates[i])  # i, not i + 1: the value may repeat
                cur.pop()

        build(0, target)
        return res
