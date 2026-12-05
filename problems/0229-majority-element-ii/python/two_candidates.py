class Solution:
    def majorityElement(self, nums: List[int]) -> List[int]:
        a = b = None
        count_a = count_b = 0
        for x in nums:
            if count_a > 0 and x == a:
                count_a += 1
            elif count_b > 0 and x == b:
                count_b += 1
            elif count_a == 0:
                a, count_a = x, 1
            elif count_b == 0:
                b, count_b = x, 1
            else:
                count_a -= 1  # x, one copy of a and one copy of b: three different values cancel
                count_b -= 1
        # the survivors are only candidates: count them for real
        candidates = []
        if count_a > 0:
            candidates.append(a)
        if count_b > 0:
            candidates.append(b)
        return [c for c in candidates if nums.count(c) > len(nums) // 3]
