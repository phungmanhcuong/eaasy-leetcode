class Solution:
    def permute(self, nums: List[int]) -> List[List[int]]:
        res = []
        cur = []
        used = [False] * len(nums)

        def build() -> None:
            if len(cur) == len(nums):
                res.append(cur[:])
                return
            for i, x in enumerate(nums):
                if used[i]:
                    continue  # already placed earlier in this arrangement
                used[i] = True
                cur.append(x)
                build()
                cur.pop()
                used[i] = False

        build()
        return res
