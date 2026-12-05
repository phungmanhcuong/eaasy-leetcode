class Solution:
    def findMatrix(self, nums: List[int]) -> List[List[int]]:
        seen = Counter()  # copies of each value placed so far
        rows = []
        for x in nums:
            r = seen[x]  # the i-th copy goes into row i
            seen[x] += 1
            if r == len(rows):
                rows.append([])
            rows[r].append(x)
        return rows
