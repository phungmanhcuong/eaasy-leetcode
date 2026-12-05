class Solution:
    def maximumSumQueries(self, nums1: List[int], nums2: List[int], queries: List[List[int]]) -> List[int]:
        pairs = sorted(zip(nums1, nums2), reverse=True)  # largest nums1 first
        order = sorted(range(len(queries)), key=lambda i: -queries[i][0])  # largest x first
        stack_b, stack_s = [], []  # nums2 rising, sums falling (from bottom to top)
        p = 0
        res = [-1] * len(queries)
        for qi in order:
            x, y = queries[qi]
            while p < len(pairs) and pairs[p][0] >= x:  # these pairs now satisfy nums1 >= x
                a, b = pairs[p]
                p += 1
                s = a + b
                while stack_s and stack_s[-1] <= s:
                    stack_b.pop()  # beaten on sum by a pair with a bigger nums2: never useful again
                    stack_s.pop()
                if not stack_b or stack_b[-1] < b:
                    stack_b.append(b)
                    stack_s.append(s)
            i = bisect_left(stack_b, y)  # the first entry with nums2 >= y has the biggest sum among those
            if i < len(stack_b):
                res[qi] = stack_s[i]
        return res
