class Solution:
    def checkArray(self, nums: List[int], k: int) -> bool:
        n = len(nums)
        end_at = [0] * (n + 1)  # how much lowering stops at each index
        active = 0  # total lowering applied to the current index by earlier windows
        for i, x in enumerate(nums):
            active -= end_at[i]
            left = x - active
            if left < 0:
                return False  # lowered too much
            if left > 0:
                if i + k > n:
                    return False  # a window starting here would run past the end
                active += left  # start `left` windows here
                end_at[i + k] += left
        return True
