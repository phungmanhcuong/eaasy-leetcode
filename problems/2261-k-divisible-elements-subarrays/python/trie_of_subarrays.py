class Solution:
    def countDistinct(self, nums: List[int], k: int, p: int) -> int:
        root = {}
        count = 0
        for i in range(len(nums)):
            node, divisible = root, 0
            for x in nums[i:]:
                if x % p == 0:
                    divisible += 1
                    if divisible > k:
                        break  # too many divisible numbers from here on
                if x not in node:  # this subarray was never seen before
                    node[x] = {}
                    count += 1
                node = node[x]
        return count
