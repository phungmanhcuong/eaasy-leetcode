class Solution:
    def subsets(self, nums: List[int]) -> List[List[int]]:
        res = []
        cur = []

        def build(start: int) -> None:
            res.append(cur[:])  # every partial choice is itself a subset
            for i in range(start, len(nums)):
                cur.append(nums[i])
                build(i + 1)
                cur.pop()

        build(0)
        return res
