class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        candidate = None
        count = 0  # how many uncancelled copies of the candidate are in hand
        for x in nums:
            if count == 0:
                candidate = x  # everything before has cancelled out: start again
            count += 1 if x == candidate else -1  # a different value cancels one copy
        return candidate
