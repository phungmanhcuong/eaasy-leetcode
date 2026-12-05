class Solution:
    def checkPossibility(self, nums: List[int]) -> bool:
        a = nums[:]
        changed = False
        for i in range(1, len(a)):
            if a[i - 1] <= a[i]:
                continue
            if changed:
                return False  # a second descent
            changed = True
            if i < 2 or a[i - 2] <= a[i]:
                a[i - 1] = a[i]  # lower the left element: nothing to its right is affected
            else:
                a[i] = a[i - 1]  # a[i] is below a[i - 2] as well: it has to be raised
        return True
