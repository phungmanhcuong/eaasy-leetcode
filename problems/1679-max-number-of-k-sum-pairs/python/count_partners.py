class Solution:
    def maxOperations(self, nums: List[int], k: int) -> int:
        waiting = Counter()  # numbers not paired yet
        pairs = 0
        for x in nums:
            if waiting[k - x]:
                waiting[k - x] -= 1  # pair x with a waiting partner
                pairs += 1
            else:
                waiting[x] += 1
        return pairs
