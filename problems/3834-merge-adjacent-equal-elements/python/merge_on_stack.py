class Solution:
    def mergeAdjacent(self, nums: List[int]) -> List[int]:
        st = []  # no two equal neighbours inside
        for v in nums:
            while st and st[-1] == v:
                v += st.pop()  # the leftmost equal pair: merge it
            st.append(v)
        return st
