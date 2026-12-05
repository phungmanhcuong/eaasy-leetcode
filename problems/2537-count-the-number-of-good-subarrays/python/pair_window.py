class Solution:
    def countGood(self, nums: List[int], k: int) -> int:
        count = Counter()
        pairs = good = left = 0  # pairs: equal pairs inside the window
        for x in nums:
            pairs += count[x]  # pairs with every copy already inside
            count[x] += 1
            while pairs >= k:  # shrink while it still has enough pairs
                count[nums[left]] -= 1
                pairs -= count[nums[left]]
                left += 1
            good += left  # starts 0..left-1 all give at least k pairs with this end
        return good
