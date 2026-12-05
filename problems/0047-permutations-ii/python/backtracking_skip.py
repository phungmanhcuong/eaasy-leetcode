class Solution:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        nums.sort()  # equal values become neighbours
        res = []
        cur = []
        used = [False] * len(nums)

        def build() -> None:
            if len(cur) == len(nums):
                res.append(cur[:])
                return
            for i, x in enumerate(nums):
                if used[i]:
                    continue
                # equal values are only ever taken left to right: copy i must wait for copy i - 1
                if i > 0 and x == nums[i - 1] and not used[i - 1]:
                    continue
                used[i] = True
                cur.append(x)
                build()
                cur.pop()
                used[i] = False

        build()
        return res
