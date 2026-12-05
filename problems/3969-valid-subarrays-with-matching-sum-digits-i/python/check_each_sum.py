class Solution:
    def countValidSubarrays(self, nums: List[int], x: int) -> int:
        count = 0
        for i in range(len(nums)):
            total = 0
            for j in range(i, len(nums)):
                total += nums[j]
                if total % 10 == x and int(str(total)[0]) == x:  # last digit, then first digit
                    count += 1
        return count
