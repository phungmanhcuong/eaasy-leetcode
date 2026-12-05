class Solution:
    def findContentChildren(self, g: List[int], s: List[int]) -> int:
        greed = sorted(g)
        child = 0  # children before this index are content
        for cookie in sorted(s):
            if child < len(greed) and cookie >= greed[child]:
                child += 1  # the smallest cookie that is big enough goes to the least greedy child
            # otherwise this cookie is too small for every remaining child: skip it
        return child
