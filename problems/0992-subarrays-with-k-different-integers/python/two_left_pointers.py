class Solution:
    def subarraysWithKDistinct(self, nums: List[int], k: int) -> int:
        count_wide = defaultdict(int)  # window [wide, right]: at most k distinct values
        count_narrow = defaultdict(int)  # window [narrow, right]: at most k - 1 distinct values
        wide = narrow = total = 0
        for x in nums:
            count_wide[x] += 1
            count_narrow[x] += 1
            while len(count_wide) > k:
                y = nums[wide]
                count_wide[y] -= 1
                if count_wide[y] == 0:
                    del count_wide[y]
                wide += 1
            while len(count_narrow) > k - 1:
                y = nums[narrow]
                count_narrow[y] -= 1
                if count_narrow[y] == 0:
                    del count_narrow[y]
                narrow += 1
            total += narrow - wide  # starts in [wide, narrow) give exactly k distinct values
        return total
