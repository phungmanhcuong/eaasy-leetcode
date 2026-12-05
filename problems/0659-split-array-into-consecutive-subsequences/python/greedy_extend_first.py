class Solution:
    def isPossible(self, nums: List[int]) -> bool:
        left = Counter(nums)  # copies of each value not yet placed
        ending = defaultdict(int)  # valid subsequences (length >= 3) ending at each value
        for x in nums:
            if left[x] == 0:
                continue  # already used as the 2nd or 3rd element of a new subsequence
            left[x] -= 1
            if ending[x - 1] > 0:
                ending[x - 1] -= 1  # extend an existing subsequence
                ending[x] += 1
            elif left[x + 1] > 0 and left[x + 2] > 0:
                left[x + 1] -= 1  # start a new one: reserve x + 1 and x + 2 now
                left[x + 2] -= 1
                ending[x + 2] += 1
            else:
                return False  # x can neither extend nor start a subsequence
        return True
