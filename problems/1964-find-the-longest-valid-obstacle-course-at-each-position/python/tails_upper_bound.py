class Solution:
    def longestObstacleCourseAtEachPosition(self, obstacles: List[int]) -> List[int]:
        tails = []  # tails[len - 1]: smallest last obstacle of a course of length len
        res = []
        for x in obstacles:
            i = bisect_right(tails, x)  # the first tail bigger than x (equal heights may repeat)
            if i == len(tails):
                tails.append(x)
            else:
                tails[i] = x
            res.append(i + 1)  # the course ending with this obstacle
        return res
