class Solution:
    def shadowPairs(self, nums: List[int]) -> int:
        n = len(nums)
        next_smaller, stack = [n] * n, []
        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] >= nums[i]:
                stack.pop()
            next_smaller[i] = stack[-1] if stack else n
            stack.append(i)
        where = defaultdict(list)
        for i, x in enumerate(nums):
            where[x].append(i)
        total = 0
        for i, x in enumerate(nums):
            end = next_smaller[i]  # partners j satisfy i < j < end
            same = where[x]
            equal = bisect_left(same, end) - bisect_left(same, i + 1)  # copies of x inside (i, end)
            total += (end - i - 1) - equal  # everything there is >= x; drop the equal ones
        return total
