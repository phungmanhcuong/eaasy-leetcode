class Solution:
    def countCompleteSubarrays(self, nums: List[int]) -> int:
        need = len(set(nums))
        count = Counter()
        total = left = 0
        for x in nums:
            count[x] += 1
            while len(count) == need:  # still complete without nums[left]?
                count[nums[left]] -= 1
                if count[nums[left]] == 0:
                    del count[nums[left]]
                left += 1
            total += left  # starts 0..left-1 all give complete subarrays ending at right
        return total
