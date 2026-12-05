class Solution:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        nums.sort()  # equal values become neighbours
        res = []
        cur = []

        def build(start: int) -> None:
            res.append(cur[:])
            for i in range(start, len(nums)):
                if i > start and nums[i] == nums[i - 1]:
                    continue  # this value was already tried as the next element at this level
                cur.append(nums[i])
                build(i + 1)
                cur.pop()

        build(0)
        return res
