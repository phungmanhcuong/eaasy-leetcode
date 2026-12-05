class Solution:
    def findDuplicates(self, nums: List[int]) -> List[int]:
        a = nums[:]
        for i in range(len(a)):
            # send a[i] to its home index a[i] - 1 until this cell holds the right value or a copy is already home
            while a[i] != i + 1 and a[a[i] - 1] != a[i]:
                home = a[i] - 1
                a[i], a[home] = a[home], a[i]
        # a value that could not go home: its home is taken by its twin
        return [v for i, v in enumerate(a) if v != i + 1]
