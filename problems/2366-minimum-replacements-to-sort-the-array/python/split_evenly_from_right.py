class Solution:
    def minimumReplacement(self, nums: List[int]) -> int:
        ops, limit = 0, nums[-1]  # everything to the left must end at or below limit
        for x in reversed(nums[:-1]):
            if x <= limit:
                limit = x
                continue
            parts = (x + limit - 1) // limit  # the fewest parts that are all <= limit
            ops += parts - 1
            limit = x // parts  # an even split makes the smallest part as large as possible
        return ops
