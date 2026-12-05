class Solution:
    def countSmaller(self, nums: List[int]) -> List[int]:
        # coordinate compression: rank of each distinct value, starting at 1
        rank = {v: r for r, v in enumerate(sorted(set(nums)), 1)}
        size = len(rank)
        tree = [0] * (size + 1)  # counts of the ranks seen so far (those to the right)
        res = [0] * len(nums)
        for i in range(len(nums) - 1, -1, -1):
            r = rank[nums[i]]
            x = r - 1
            smaller = 0
            while x > 0:  # how many seen values have a rank <= r - 1
                smaller += tree[x]
                x -= x & -x
            res[i] = smaller
            x = r
            while x <= size:  # record this value
                tree[x] += 1
                x += x & -x
        return res
