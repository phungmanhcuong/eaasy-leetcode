class Solution:
    def combinationSum2(self, candidates: List[int], target: int) -> List[List[int]]:
        candidates.sort()
        res = []
        cur = []

        def build(start: int, remaining: int) -> None:
            if remaining == 0:
                res.append(cur[:])
                return
            for i in range(start, len(candidates)):
                if candidates[i] > remaining:
                    break
                if i > start and candidates[i] == candidates[i - 1]:
                    continue  # the same value was already tried at this position of the combination
                cur.append(candidates[i])
                build(i + 1, remaining - candidates[i])  # i + 1: each element once
                cur.pop()

        build(0, target)
        return res
