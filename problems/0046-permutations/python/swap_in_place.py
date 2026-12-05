class Solution:
    def permute(self, nums: List[int]) -> List[List[int]]:
        res = []

        def build(pos: int) -> None:
            """nums[:pos] is fixed; every value of nums[pos:] takes position pos in turn."""
            if pos == len(nums):
                res.append(nums[:])
                return
            for i in range(pos, len(nums)):
                nums[pos], nums[i] = nums[i], nums[pos]
                build(pos + 1)
                nums[pos], nums[i] = nums[i], nums[pos]  # undo

        build(0)
        return res
