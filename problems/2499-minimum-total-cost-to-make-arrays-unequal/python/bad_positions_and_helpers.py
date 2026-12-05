class Solution:
    def minimumTotalCost(self, nums1: List[int], nums2: List[int]) -> int:
        cost = bad = 0  # bad: positions where the two arrays match (they must move)
        count = Counter()  # how often each value sits at a bad position
        for i, (a, b) in enumerate(zip(nums1, nums2)):
            if a == b:
                cost += i
                bad += 1
                count[a] += 1
        if not bad:
            return 0
        top, c = count.most_common(1)[0]  # the most common value at bad positions
        extra = 2 * c - bad  # helpers still needed so `top` can be spread out
        for i, (a, b) in enumerate(zip(nums1, nums2)):
            if extra <= 0:
                break
            if a != b and a != top and b != top:
                cost += i  # a position that can take a `top` without causing a new match
                extra -= 1
        return -1 if extra > 0 else cost
