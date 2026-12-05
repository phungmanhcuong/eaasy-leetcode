class Solution:
    def findContentChildren(self, g: List[int], s: List[int]) -> int:
        greed = sorted(g)
        cookies = sorted(s)
        content = 0
        j = len(cookies) - 1  # the largest cookie left
        for need in reversed(greed):  # greediest child first
            if j >= 0 and cookies[j] >= need:
                content += 1
                j -= 1
            # otherwise no cookie can satisfy this child: move on to a less greedy one
        return content
